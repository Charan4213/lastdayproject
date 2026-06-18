package com.blackboxai.librarymanagement.web;

import com.blackboxai.librarymanagement.domain.Member;
import com.blackboxai.librarymanagement.service.LibraryService;
import com.blackboxai.librarymanagement.web.dto.RegisterMemberRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final LibraryService libraryService;

    public MemberController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @PostMapping
    public Member register(@Valid @RequestBody RegisterMemberRequest req) {
        return libraryService.registerMember(req.name(), req.email(), req.phone());
    }
}
