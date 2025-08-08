package com.wb21.daycare.service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wb21.daycare.dto.ChildDto;
import com.wb21.daycare.dto.SimpleParentDto;
import com.wb21.daycare.model.Child;
// import com.wb21.daycare.model.Group;
import com.wb21.daycare.model.Parent;
import com.wb21.daycare.model.ParentChild;
import com.wb21.daycare.repository.ChildRepository;
import com.wb21.daycare.repository.ParentChildRepository;
import com.wb21.daycare.repository.ParentRepository;

@Service
public class ChildService {

    @Autowired
    private ChildRepository childRepository;

    @Autowired
    private ParentRepository parentRepository;

    @Autowired
    private ParentChildRepository parentChildRepository;


    public ChildDto toDto(Child child) {
        List<SimpleParentDto> parentDtos = child.getParents().stream()
            .map(parent -> new SimpleParentDto(
                parent.getId(),
                parent.getUser().getFirstName() + " " + parent.getUser().getLastName(),
                parent.getUser().getEmail()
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
    }

public List<ChildDto> getAllChildDtos() {
    return childRepository.findAll().stream().map(this::toDto).toList();
}

public ChildDto getChildDtoById(Long id) {
    return toDto(childRepository.findById(id).orElseThrow());
}




    public List<Child> getAllChildren() {
        return childRepository.findAll();
    }

    public Child getChildById(Long childId) {
        return childRepository.findById(childId).orElseThrow();
    }

    public Child createChild(Child child) {
        return childRepository.save(child);
    }

    public Child updateChild(Long childId, Child updatedChild) {
        Child existing = getChildById(childId);
        existing.setFirstName(updatedChild.getFirstName());
        existing.setLastName(updatedChild.getLastName());
        existing.setBirthDate(updatedChild.getBirthDate());
        existing.setAddress(updatedChild.getAddress());
        // existing.setPhoto(updatedChild.getPhoto());
        existing.setNotes(updatedChild.getNotes());
        return childRepository.save(existing);
    }

    public void deleteChild(Long childId) {
        Child child = getChildById(childId); // throws if not found
        
        
        // Unlink from all parents
        for (Parent parent : child.getParents()) {
            parent.getChildren().remove(child); // remove child from parent's list
        }

        child.getParents().clear(); // clear parent's side from child

        childRepository.save(child); // update links
        childRepository.delete(child);
    }

    // public Child assignGroup(Long childId, Group group) {
    //     Child child = getChildById(childId); // throws if not found
    //     child.setGroup(group);
    //     return childRepository.save(child);
    // }

    public void linkParent(Long childId, Long parentId) {
        Child child = childRepository.findById(childId)
            .orElseThrow(() -> new NoSuchElementException("Child not found with ID: " + childId));
        
        Parent parent = parentRepository.findById(parentId)
            .orElseThrow(() -> new NoSuchElementException("Parent not found with ID: " + parentId));

        ParentChild link = new ParentChild();
        link.setChild(child);
        link.setParent(parent);
        parentChildRepository.save(link);
    }

    public List<Parent> getParentsByChildId(Long childId) {
        childRepository.findById(childId)
            .orElseThrow(() -> new NoSuchElementException("Child not found"));

        List<ParentChild> links = parentChildRepository.findByChild_Id(childId);

        return links.stream()
            .map(ParentChild::getParent)
            .collect(Collectors.toList());
    }

}
