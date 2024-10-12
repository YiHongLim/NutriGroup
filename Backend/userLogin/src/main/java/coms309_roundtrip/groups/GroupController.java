package coms309_roundtrip.groups;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/groups")
public class GroupController {

    @Autowired
    private GroupRepository groupRepository;

    @GetMapping
    public ResponseEntity<List<Group>> getAllGroups() {
        List<Group> groups = groupRepository.findAll();
        if (groups.isEmpty()) {
            // Return a 204 No Content if the list is empty
            return ResponseEntity.noContent().build();
        }
        // Return the list of groups along with an HTTP 200 OK
        return ResponseEntity.ok(groups);
    }

    @PostMapping
    public Group createGroup(@RequestBody Group group) {
        return groupRepository.save(group);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Group> getGroupById(@PathVariable Long id) {
        return groupRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Group> updateGroup(@PathVariable Long id, @RequestBody Group group) {
        return groupRepository.findById(id)
                .map(existingGroup -> {
                    // Update group name if provided
                    if (group.getGroupName() != null && !group.getGroupName().isEmpty()) {
                        existingGroup.setGroupName(group.getGroupName());
                    }

                    // Update members if provided (optional, check if non-null)
                    if (group.getMembers() != null) {
                        existingGroup.setMembers(group.getMembers());  // Ensure the members exist and are valid
                    }

                    // Save updated group
                    Group updatedGroup = groupRepository.save(existingGroup);
                    return ResponseEntity.ok(updatedGroup);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGroup(@PathVariable Long id) {
        return groupRepository.findById(id)
                .map(group -> {
                    groupRepository.delete(group);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
