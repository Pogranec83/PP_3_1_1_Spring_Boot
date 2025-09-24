package com.example.PP_3_1_1_SpringBoot.controller;

import com.example.PP_3_1_1_SpringBoot.model.User;
import com.example.PP_3_1_1_SpringBoot.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;


@Controller
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public String getAllUsers(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "user-list";
    }

    @GetMapping("/user-create")
    public String createUserForm(User user) {
        return "user-create";
    }

    @PostMapping("/user-create")
    public String createUser(User user) {
        userService.saveNewUser(user);
        return "redirect:/users";
    }

    @GetMapping("user-delete/{id}")
    public String deleteUser(@PathVariable("id") Long id) {
        userService.deleteUserById(id);
        return "redirect:/users";
    }

    @GetMapping("/user-update/{id}")
    public String updateUserForm (@PathVariable ("id") Long id, Model model) {
        User user = userService.getUserById(id);
        model.addAttribute("user", user);
        return "/user-update";
    }

    @PostMapping("/user-update")
    public String updateUser(User user) {
        userService.saveNewUser(user);
        return "redirect:/users";
    }
}

//@GetMapping()
//public String showAllUsers(Model model) {
//    model.addAttribute("person", usersService.getAllUsers());
//    return "index";
//}
//
//@GetMapping("/show")
//public String showUser(@RequestParam("id") long id, Model model) {
//    model.addAttribute("person", usersService.getUserById(id));
//    return "show";
//}
//
//@GetMapping("/new")
//public String newUser(@ModelAttribute("person") User user) {
//    return "new";
//}
//
//@PostMapping("/create")
//public String create(@ModelAttribute("person") @Valid User user,
//                     BindingResult bindingResult) {
//    if (bindingResult.hasErrors()) {
//        return "new";
//    }
//    usersService.saveNewUser(user);
//    return "redirect:/users";
//}
//
//@GetMapping("/edit")
//public String edit(@RequestParam("id") long id, Model model) {
//    model.addAttribute("person", usersService.getUserById(id));
//    return "edit";
//}
//
//@PostMapping("/update")
//public String update(@ModelAttribute("person") @Valid User user,
//                     BindingResult bindingResult) {
//    if (bindingResult.hasErrors()) {
//        return "edit";
//    }
//    usersService.updateUser(user);
//    return "redirect:/users";
//}
//
//@PostMapping("/delete")
//public String delete(@RequestParam("id") long id) {
//    usersService.deleteUserById(id);
//    return "redirect:/users";
//}
