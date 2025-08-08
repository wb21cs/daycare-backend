package com.wb21.daycare.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.wb21.daycare.dto.ChildDto;
import com.wb21.daycare.dto.CreateParentRequest;
import com.wb21.daycare.dto.ParentDto;
import com.wb21.daycare.dto.SimpleParentDto;
import com.wb21.daycare.dto.SimpleUserDto;
import com.wb21.daycare.model.Child;
import com.wb21.daycare.model.Parent;
import com.wb21.daycare.model.ParentChild;
import com.wb21.daycare.model.User;
import com.wb21.daycare.repository.ParentChildRepository;
import com.wb21.daycare.repository.ParentRepository;
import com.wb21.daycare.repository.UserRepository;

@Service
public class ParentService {
    
    @Autowired
    private ParentRepository parentRepository;
    
    @Autowired
    private ParentChildRepository parentChildRepository;
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public ParentDto toDto(Parent parent) {
        User user = parent.getUser();
        SimpleUserDto userDto = new SimpleUserDto(
            user.getId(),
            user.getFirstName(),
            user.getLastName(),
            user.getEmail(),
            user.getRole().name(),
            user.getCreationDate()
        );

        return new ParentDto(
            parent.getId(),
            parent.getRelationToChild(),
            parent.getPhoneNumber(),
            parent.getWorkPhone(),
            userDto
        );
    }

    public List<ParentDto> getAllParentDtos() {
        return parentRepository.findAll().stream()
            .map(this::toDto)
            .toList();
    }

    public ParentDto getParentByUserId(Long userId) {
        Parent parent = parentRepository.findByUserId(userId)
            .orElseThrow(() -> new NoSuchElementException("Parent not found"));
        return toDto(parent);
        
    }

    public Parent createParent(CreateParentRequest req) {
        if (userRepository.existsByEmail(req.email())) {
            throw new DataIntegrityViolationException("Email already in use.");
        }

        User user = User.builder()
            .firstName(req.firstName())
            .lastName(req.lastName())
            .email(req.email())
            .password(passwordEncoder.encode(req.password()))
            .role(User.Role.ROLE_PARENT)
            .build();

        user = userRepository.save(user);

        Parent parent = Parent.builder()
            .relationToChild(req.relationToChild())
            .phoneNumber(req.phoneNumber())
            .workPhone(req.workPhone())
            .user(user)
            .build();

        return parentRepository.save(parent);
    }

    public List<Parent> getAllParents() {
        return parentRepository.findAll();
    }

    public List<ChildDto> getChildrenByParentId(Long parentId) {
        parentRepository.findById(parentId)
            .orElseThrow(() -> new NoSuchElementException("Parent not found"));

        List<ParentChild> links = parentChildRepository.findByParent_Id(parentId);

        return links.stream()
        .map(link -> {
            Child child = link.getChild();

            List<SimpleParentDto> parentDtos = child.getParents().stream()
                .map(parent -> new SimpleParentDto(
                    parent.getId(),
                    parent.getRelationToChild(),
                    parent.getPhoneNumber()
                ))
                .toList();

            return new ChildDto(
                child.getId(),
                child.getFirstName(),
                child.getLastName(),
                child.getBirthDate(),
                child.getAddress(),
                child.getNotes(),
                parentDtos
            );
        })
        .toList();


    }
}
