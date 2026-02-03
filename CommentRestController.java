package restControllers;

import dao.DaoFactory;
import dao.NotFoundException;
import dao.interfaces.CommentsDao;
import data.Comment;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
public class CommentRestController {

    private final CommentsDao commentsDao = DaoFactory.INSTANCE.getCommentsDao();

    @GetMapping("/comments/{id}")
    public Comment findById(@PathVariable long id) {
        Comment comment = commentsDao.findById(id);
        if (comment == null) {
            throw new NotFoundException("Comment with id " + id + " not found");
        }
        return comment;
    }

    @GetMapping("/comments/review/{reviewId}")
    public List<Comment> findByReview(@PathVariable long reviewId) {
        List<Comment> comments = commentsDao.findByReview(reviewId);
        if (comments.isEmpty()) {
            throw new NotFoundException("No comments for review " + reviewId);
        }
        return comments;
    }

    @GetMapping("/comments/thread/{reviewId}")
    public List<Comment> findThread(@PathVariable long reviewId) {
        List<Comment> comments = commentsDao.findThread(reviewId);
        if (comments.isEmpty()) {
            throw new NotFoundException("No comment thread for review " + reviewId);
        }
        return comments;
    }

    @GetMapping("/comments/game/{reviewId}")
    public List<Comment> findByGame(@PathVariable long reviewId) {
        List<Comment> comments = commentsDao.findByGame(reviewId);
        if (comments.isEmpty()) {
            throw new NotFoundException("No comments for review " + reviewId);
        }
        return comments;
    }

    @GetMapping("/comments/user/{userId}")
    public List<Comment> findByUser(@PathVariable long userId) {
        List<Comment> comments = commentsDao.findByUser(userId);
        if (comments.isEmpty()) {
            throw new NotFoundException("No comments for user " + userId);
        }
        return comments;
    }

    /*
        {
        "id_user": 11,
        "id_review": 1,
        "description": "Tomuver pravdu hovoris"
        }
     */
    @PostMapping("/comments")
    @ResponseStatus(HttpStatus.CREATED)
    public Comment create(@RequestBody Comment comment) {
        comment.setDate(LocalDateTime.now());
        return commentsDao.create(comment);
    }

    @DeleteMapping("/comments/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        if (commentsDao.findById(id) == null) {
            throw new NotFoundException("Comment with id " + id + " not found");
        }
        commentsDao.delete(id);
    }
}
