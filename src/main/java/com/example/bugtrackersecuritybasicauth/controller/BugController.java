package com.example.bugtrackersecuritybasicauth.controller;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.bugtrackersecuritybasicauth.dto.BugResponseDTO;
import com.example.bugtrackersecuritybasicauth.dto.MetaData;
import com.example.bugtrackersecuritybasicauth.service.BugService;

@RestController
@RequestMapping("/bugs")
public class BugController {
    private final BugService bugService;
    public BugController(BugService bugService){
        this.bugService = bugService;
    }

    
    @GetMapping("/all")
    public ResponseEntity<List<BugResponseDTO>> getAllBugsWithoutFilter() {
        List<BugResponseDTO> bugs = bugService.getAllBugs();
        return ResponseEntity.ok(bugs);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<BugResponseDTO>> getBugsByStatus(@PathVariable String status) {
        List<BugResponseDTO> bugs = bugService.filterByStatus(status);
        return ResponseEntity.ok(bugs);
    }
    
    @GetMapping("/assignee/{assignee}")
    public ResponseEntity<List<BugResponseDTO>> getBugsByAssignee(@PathVariable String assignee) {
        List<BugResponseDTO> bugs = bugService.filterByAssignee(assignee);
        return ResponseEntity.ok(bugs);
    }
    
    @GetMapping("/project/{project}")
    public ResponseEntity<List<BugResponseDTO>> getBugsByProject(@PathVariable String project) {
        List<BugResponseDTO> bugs = bugService.filterByProject(project);
        return ResponseEntity.ok(bugs);
    }
    
    @GetMapping("/title/{title}")
    public ResponseEntity<List<BugResponseDTO>> getBugsByTitle(@PathVariable String title) {
        List<BugResponseDTO> bugs = bugService.filterByTitle(title);
        return ResponseEntity.ok(bugs);
    }
    @GetMapping("/page")
    public ResponseEntity<Page<BugResponseDTO>> getAllBugsPaginated(Pageable pageable) {
        Page<BugResponseDTO> bugs = bugService.getAllBugs(pageable);
        return ResponseEntity.ok(bugs);
    }
    @GetMapping("/metadata")
    public ResponseEntity<MetaData> getMetaInfo(Pageable pageable){
        return ResponseEntity.ok(bugService.getMetaData(pageable));
    }
    @GetMapping("/search")
    public ResponseEntity<Page<BugResponseDTO>> searchBug(@RequestParam(required = false) String title,
                                                          @RequestParam(required = false) String status,
                                                          @RequestParam(required = false) String assignee,
                                                          Pageable pageable){
        return ResponseEntity.ok(bugService.searchBug(title, status, assignee, pageable));
    }
    @GetMapping("/changedefaultindex")
    public ResponseEntity<Page<BugResponseDTO>> changeIndexBugs(@RequestParam(defaultValue = "1")int pageNumber,
                                                                @RequestParam(defaultValue = "10")int size){
        Pageable pageable=PageRequest.of(pageNumber-1, size);
        return ResponseEntity.ok(bugService.changeDefaultIndex(pageable));
    }

    @GetMapping("/sorted-nulls")
    public ResponseEntity<Page<BugResponseDTO>> getBugsWithNullsLast(@RequestParam(defaultValue = "0") int page,
                                                                     @RequestParam(defaultValue = "10") int size){
        try {
            Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Order.asc("status").nullsLast()));
            Page<BugResponseDTO> bugs = bugService.getAllBugs(pageable);
            return ResponseEntity.ok(bugs);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
   
}
