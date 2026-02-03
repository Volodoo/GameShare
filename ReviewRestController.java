package restControllers;

import dao.DaoFactory;
import dao.NotFoundException;
import dao.interfaces.ReviewDao;
import data.Review;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
public class ReviewRestController {

    private final ReviewDao reviewDao = DaoFactory.INSTANCE.getReviewDao();

    @GetMapping("/reviews/{id}")
    public Review findReviewById(@PathVariable long id) {
        Review review = reviewDao.findById(id);
        if (review == null) {
            throw new NotFoundException("Review with id " + id + " not found");
        }
        return review;
    }

    @GetMapping("/reviews/game/{gameId}")
    public List<Review> findReviewsByGame(@PathVariable long gameId) {
        List<Review> reviews = reviewDao.findByGame(gameId);
        if (reviews.isEmpty()) {
            throw new NotFoundException("No reviews for game " + gameId);
        }
        return reviews;
    }

    @GetMapping("/reviews/user/{userId}")
    public List<Review> findReviewsByUser(@PathVariable long userId) {
        List<Review> reviews = reviewDao.findByUser(userId);
        if (reviews.isEmpty()) {
            throw new NotFoundException("No reviews for user " + userId);
        }
        return reviews;
    }


    /*
    {
            "id_user": 11,
            "id_game": 3,
            "score": 1,
            "description": "Super hra stale hrajem",
            "title": "Najlepisa Hra"
    }
     */
    @PostMapping("/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public Review createReview(@RequestBody Review review) {
        review.setCreate_at(LocalDateTime.now());
        System.out.printf(review.toString());
        return reviewDao.createReview(review);
    }

    /*
        {
            "id": ??,
            "id_user": 11,
            "id_game": 3,
            "score": 1,
            "description": "Super hra stale hrajem",
            "title": "Najlepisa Hra"
        }

     */
    @PutMapping("/reviews")
    public boolean updateReview(@RequestBody Review review) {
        if (reviewDao.findById(review.getId()) == null) {
            return false;
        }

        return reviewDao.update(review);
    }

    @DeleteMapping("/reviews/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReview(@PathVariable long id) {
        if (reviewDao.findById(id) == null) {
            throw new NotFoundException("Review with id " + id + " not found");
        }
        reviewDao.delete(id);
    }

    @GetMapping("/reviews/game/average/{gameId}")
    public double getAverageRatingForGame(@PathVariable long gameId) {
        List<Review> reviews = reviewDao.findByGame(gameId);
        if (reviews.isEmpty()) {
            throw new NotFoundException("No reviews for game " + gameId);
        }
        return reviewDao.computeAverageRatingForGame(gameId);
    }

    // http://localhost:8080/reviews/exists?gameId=?&userId=?
    @GetMapping("/reviews/exists")
    public boolean userAlreadyReviewed(
            @RequestParam long gameId,
            @RequestParam long userId
    ) {
        return reviewDao.userAlreadyReviewed(userId, gameId);
    }
}
