package com.website.linenshop.controller;

import com.website.linenshop.model.UserModel;
import com.website.linenshop.service.RoleService;
import com.website.linenshop.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    private final RoleService roleService;

    public UserController(UserService userService,
                          RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    @GetMapping
    public String getAllUsers(Model model,
                              @RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "10") int size) {
        return prepareUserListView(model, page, size);
    }

    @GetMapping("/searchById")
    public String findUserById(@RequestParam int id, Model model) {
        UserModel user = userService.findUserById(id);
        model.addAttribute("users", user != null ? List.of(user) : List.of());
        model.addAttribute("totalPages", 1);
        model.addAttribute("currentPage", 0);
        model.addAttribute("roles", roleService.findAllRoles());
        return "userList";
    }

    @GetMapping("/searchByLogin")
    public String findUsersByLogin(@RequestParam String login, Model model,
                                   @RequestParam(defaultValue = "0") int page,
                                   @RequestParam(defaultValue = "10") int size) {
        List<UserModel> users = userService.findUsersByLogin(login);
        model.addAttribute("users", users);
        model.addAttribute("totalPages", (int) Math.ceil((double) users.size() / size));
        model.addAttribute("currentPage", page);
        model.addAttribute("roles", roleService.findAllRoles());
        return "userList";
    }

    @GetMapping("/form")
    public String showUserForm(Model model,
                               @RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "10") int size) {
        model.addAttribute("showForm", true);
        return prepareUserListView(model, page, size);
    }

    @PostMapping("/add")
    public String addUser(
            @RequestParam String name,
            @RequestParam String surname,
            @RequestParam String lastName,
            @RequestParam String phoneNum,
            @RequestParam String login,
            @RequestParam String password,
            @RequestParam(required = false) Integer roleId,
            Model model) {

        try {
            UserModel newUser = new UserModel();
            newUser.setName(name);
            newUser.setSurname(surname);
            newUser.setLastName(lastName);
            newUser.setPhoneNum(phoneNum);
            newUser.setLogin(login);
            newUser.setPassword(password);

            if (roleId != null) {
                newUser.setRole(roleService.findRoleById(roleId));
            }

            userService.addUser(newUser);
            return "redirect:/users";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("showForm", true);
            return prepareUserListView(model, 0, 10);
        }
    }

    @PostMapping("/update")
    public String updateUser(
            @RequestParam int id,
            @RequestParam String name,
            @RequestParam String surname,
            @RequestParam String lastName,
            @RequestParam String phoneNum,
            @RequestParam String login,
            @RequestParam String password,
            @RequestParam int roleId) {

        UserModel updatedUser = new UserModel(
                id, name, surname, lastName,
                phoneNum, login, password,
                roleService.findRoleById(roleId)
        );
        userService.updateUser(updatedUser);
        return "redirect:/users";
    }

    @PostMapping("/delete")
    public String deleteUser(@RequestParam int id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }

    private String prepareUserListView(Model model, int page, int size) {
        model.addAttribute("users", userService.findUsersPaginated(page, size));
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", (int) Math.ceil((double) userService.countUsers() / size));
        model.addAttribute("roles", roleService.findAllRoles());
        return "userList";
    }
}
