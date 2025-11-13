package org.example.main;

import org.example.dao.UserDAO;
import org.example.model.User;
import org.example.service.*;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserService userService = new UserService();
        ProfileService profileService = new ProfileService();
        PostService postService = new PostService();
        CommentService commentService = new CommentService();
        LikeService likeService = new LikeService();

        System.out.println("1. Register  2. Login");
        int choice = sc.nextInt();
        sc.nextLine();

        User loggedIn = null;

        if (choice == 1) {
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Password: ");
            String pass = sc.nextLine();
            userService.register(name, email, pass);

            // After registration → prompt for login
            System.out.println("\nNow please login:");
            System.out.print("Email: ");
            email = sc.nextLine();
            System.out.print("Password: ");
            pass = sc.nextLine();
            loggedIn = userService.login(email, pass);
        } else {
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Password: ");
            String pass = sc.nextLine();
            loggedIn = userService.login(email, pass);
        }

        if (loggedIn != null) {
            while (true) {
                System.out.println("\n1.Profile 2.Post 3.Comment 4.Like 5.View Feed 6.Exit");
                int act = sc.nextInt();
                sc.nextLine();

                switch (act) {
                    case 1:
                        System.out.print("Bio: ");
                        String bio = sc.nextLine();
                        System.out.print("Location: ");
                        String loc = sc.nextLine();
                        System.out.print("Website: ");
                        String site = sc.nextLine();
                        profileService.create(loggedIn.getId(), bio, loc, site);
                        break;

                    case 2:
                        System.out.print("Enter post content: ");
                        String content = sc.nextLine();
                        postService.create(loggedIn.getId(), content);
                        break;

                    case 3:
                        System.out.print("Post ID: ");
                        String pid1 = sc.nextLine();
                        System.out.print("Comment: ");
                        String text = sc.nextLine();
                        commentService.addComment(loggedIn.getId(), pid1, text);
                        break;

                    case 4:
                        System.out.print("Post ID to like: ");
                        String pid2 = sc.nextLine();
                        likeService.addLike(loggedIn.getId(), pid2);
                        break;

                    case 5:
                        postService.viewAll();
                        break;

                    case 6:
                        System.out.println(" Sucessfully Logged out. Bye!");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } else {
            System.out.println("Login failed. Restart the app.");
        }
    }
}


