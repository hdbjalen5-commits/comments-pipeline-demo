package edu.shadsluiter.comments.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import edu.shadsluiter.comments.data.CommentsDAO;
import edu.shadsluiter.comments.model.AppComment;

@Controller
public class MainController {

    // Simple in-memory DAO instance
    private final CommentsDAO commentsDAO = new CommentsDAO();

    // Show and filter comments by author
    @GetMapping("/")
    public String index(
            @RequestParam(required = false) String author,
            Model model) {

        List<AppComment> allComments = commentsDAO.getComments();
        List<AppComment> filteredComments = new ArrayList<>();

        if (author == null || author.isBlank()) {
            filteredComments.addAll(allComments);
        } else {
            for (AppComment comment : allComments) {
                if (comment.getAuthor().equalsIgnoreCase(author.trim())) {
                    filteredComments.add(comment);
                }
            }
        }

        model.addAttribute("comments", filteredComments);
        model.addAttribute("displayedCount", filteredComments.size());
        model.addAttribute("totalCount", allComments.size());
        model.addAttribute("authorFilter", author);

        return "index";
    }

    // Handle the form submission
    @PostMapping("/submitComment")
    public String submitComment(String author, String content) {
        commentsDAO.addComment(author, content);

        // Redirect to prevent duplicate submissions
        return "redirect:/";
    }
}