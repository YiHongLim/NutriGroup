package coms309_roundtrip.groups;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/groups")
public class GroupController {

    @Autowired
    private GroupRepository groupRepository;

    @Operation(summary = "Get all groups")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Groups retrieved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Group.class))),
            @ApiResponse(responseCode = "204", description = "No groups found", content = @Content)
    })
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



    @Operation(summary = "Get a group by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Group retrieved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Group.class))),
            @ApiResponse(responseCode = "404", description = "Group not found", content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<Group> getGroupById(@PathVariable Long id) {
        return groupRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Create a new group")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Group created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Group.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input provided", content = @Content)
    })
    @PostMapping
    public Group createGroup(@RequestBody Group group) {
        return groupRepository.save(group);
    }


    @Operation(summary = "Update an existing group")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Group updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Group.class))),
            @ApiResponse(responseCode = "404", description = "Group not found", content = @Content)
    })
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

    @Operation(summary = "Delete a group by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Group deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Group not found", content = @Content)
    })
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
