package com.wb21.daycare.controller;


import com.wb21.daycare.model.Child;
// import com.wb21.daycare.model.Group;
import com.wb21.daycare.model.MedicalInfo;
// import com.wb21.daycare.repository.GroupRepository;
import com.wb21.daycare.service.ChildService;
import com.wb21.daycare.service.MedicalInfoService;


import org.springframework.web.bind.annotation.*;

import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;






@RestController
@RequestMapping("/children")
public class ChildController {

    @Autowired
    private ChildService childService;

    // @Autowired
    // private GroupRepository groupRepository;

    @Autowired
    private MedicalInfoService medicalInfoService;

    // POST /children
    @PostMapping("")
    public ResponseEntity<?> postCreateChild(@RequestBody(required = false) Child child) {
        try {
            
            if (child == null) {
                return ResponseEntity.badRequest().body("Request body is missing.");
            }

            if (child.getFirstName() == null || child.getFirstName().isBlank()) {
                return ResponseEntity.badRequest().body("Child name is required.");
            }

            if (child.getLastName() == null || child.getLastName().isBlank()) {
                return ResponseEntity.badRequest().body("Child name is required.");
            }

            if (child.getBirthDate() == null) {
                return ResponseEntity.badRequest().body("Birth date is required.");
            }

            Child saved = childService.createChild(child);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Validation error: " + e.getMessage());
        
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.badRequest().body("Constraint violation or invalid data.");
        
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Unexpected error: " + e.getMessage());
        }
    }

    // GET /children
    @GetMapping
    public ResponseEntity<?> getChildren() {
        try {
            return ResponseEntity.ok(childService.getAllChildDtos());
        
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Failed to retrieve children.");
        }
    }

    // GET /children/{childId}
    @GetMapping("/{childId}")
    public ResponseEntity<?> getChildById(@PathVariable Long childId) {
        try {
            return ResponseEntity.ok(childService.getChildDtoById(childId));
        
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Child not found.");
        
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Error retrieving child.");
        }
    }

    // PUT /children/{childId}
    @PutMapping("/{childId}")
    public ResponseEntity<?> putChildById(@PathVariable Long childId, @RequestBody Child updated) {
        try {

            Child saved = childService.updateChild(childId, updated);
            return ResponseEntity.ok(saved);

        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Child not found.");
        
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Validation error: " + e.getMessage());
        
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Update failed.");
        }
    }

    // DELETE /children/{childId}
    @DeleteMapping("/{childId}")
    public ResponseEntity<?> deleteChild(@PathVariable Long childId) {
        try {
            childService.deleteChild(childId);
            return ResponseEntity.noContent().build();
        
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Child not found.");
        
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Deletion failed.");
        }
    }

    // // PUT /children/{childId}/group/{groupId}
    // @PutMapping("/{childId}/group/{groupId}")
    // public ResponseEntity<?> putAssignGroup(@PathVariable Long childId, @PathVariable Long groupId) {
    //     try {
    //         Group group = groupRepository.findById(groupId)
    //                 .orElseThrow(() -> new NoSuchElementException("Group not found."));
    //         Child updated = childService.assignGroup(childId, group);
    //         return ResponseEntity.ok(updated);
        
    //     } catch (NoSuchElementException e) {
    //         return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        
    //     } catch (Exception e) {
    //         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
    //                              .body("Group assignment failed.");
    //     }
    // }

    // POST /children/{childId}/parents/{parentId}
    @PostMapping("/{childId}/parents/{parentId}")
    public ResponseEntity<?> postLinkChildToParent(@PathVariable Long childId, @PathVariable Long parentId) {
        try {
            childService.linkParent(childId, parentId);
            return ResponseEntity.ok("Parent linked to child.");
        
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Failed to link parent.");
        }
    }

    // GET /children/{childId}/parents
    @GetMapping("/{childId}/parents")
    public ResponseEntity<?> getParentsByChildId(@PathVariable Long childId) {
        try {
            return ResponseEntity.ok(childService.getParentsByChildId(childId));
        
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Child not found.");
        
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Failed to retrieve parents.");
        }
    }

    // GET /children/{childId}/medical
    @GetMapping("/{childId}/medical")
    public ResponseEntity<?> getMethodName(@PathVariable Long childId) {
        try {
            return ResponseEntity.ok(medicalInfoService.getMedInfoByChildId(childId));
        
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Medical information not found.");
        
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Failed to retrieve medical information.");
        }
    }

    // POST /children/{childId}/medical-info
    @PostMapping("/{childId}/medical-info")
    public ResponseEntity<?> postCreateMedInfo(@PathVariable Long childId, @RequestBody(required = false) MedicalInfo medicalInfo) {
        try {
            if (medicalInfo == null) {
                return ResponseEntity.badRequest().body("Request body is missing.");
            }

            MedicalInfo saved = medicalInfoService.createMedInfo(childId, medicalInfo);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);

        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Validation error: " + e.getMessage());

        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.badRequest().body("Constraint violation or invalid data.");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body("Unexpected error: " + e.getMessage());
        }
    }
    
}
