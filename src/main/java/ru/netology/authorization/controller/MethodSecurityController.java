package ru.netology.authorization.controller;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.security.RolesAllowed;

@RestController
@RequestMapping("/methods")
public class MethodSecurityController {

    @Secured("ROLE_READ")
    @GetMapping("/read")
    public String read() {
        return "Read access";
    }

    @RolesAllowed("WRITE")
    @GetMapping("/write")
    public String write() {
        return "Write access";
    }

    @PreAuthorize("hasAnyRole('WRITE', 'DELETE')")
    @GetMapping("/write-or-delete")
    public String writeOrDelete() {
        return "Write or delete access";
    }

    @PreAuthorize("#username == authentication.name")
    @GetMapping("/user")
    public String user(@RequestParam("username") String username) {
        return "Hello, " + username;
    }
}
