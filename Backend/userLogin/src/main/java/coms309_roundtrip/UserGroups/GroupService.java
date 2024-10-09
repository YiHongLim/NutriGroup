package coms309_roundtrip.UserGroups;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupService {

    @Autowired
    private GroupRepository groupRepository;

    // Get all groups
    public List<UserGroup> getAllGroups() {
        return groupRepository.findAll();
    }

    // Save a new gorup
    public UserGroup saveGroup(UserGroup userGroup) {
        return groupRepository.save(userGroup);
    }

    // Find a group by its ID
    public UserGroup findGroupById(Long id) {
        return groupRepository.findById(id).orElse(null);
    }

    // Update a group by its ID

    // Delete a group by its ID
    public void deleteGroup(Long id) {
        groupRepository.deleteById(id);
    }
}
