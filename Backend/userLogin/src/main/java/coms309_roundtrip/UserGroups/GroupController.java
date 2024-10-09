package coms309_roundtrip.UserGroups;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/group")
public class GroupController {

    @Autowired
    private GroupService groupService;

    @GetMapping
    public List<UserGroup> getAllGroups() {
        return groupService.getAllGroups();
    }

    @PostMapping
    public UserGroup saveGroup(@RequestBody UserGroup userGroup) {
        return groupService.saveGroup(userGroup);
    }

    @GetMapping("/{id}")
    public UserGroup getGroupById(@PathVariable Long id) {
        return groupService.findGroupById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteGroup(@PathVariable Long id) {
        groupService.deleteGroup(id);
    }
}
