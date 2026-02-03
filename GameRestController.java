package restControllers;

import dao.DaoFactory;
import dao.NotFoundException;
import dao.interfaces.GameDao;
import data.Game;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class GameRestController {

    private final GameDao gameDao = DaoFactory.INSTANCE.getGameDao();

    @GetMapping("/games")
    public List<Game> findAllGames() {
        List<Game> games = gameDao.findAll();
        if (games.isEmpty()) {
            throw new NotFoundException("No games found");
        }
        return games;
    }

    @GetMapping("/games/{id}")
    public Game findGameById(@PathVariable long id) {
        Game game = gameDao.findById(id);
        if (game == null) {
            throw new NotFoundException("Game with id " + id + " not found");
        }
        return game;
    }

    @GetMapping("/games/name/{name}")
    public Game findByName(@PathVariable String name) {
        Game game = gameDao.findByName(name);
        if (game == null) {
            throw new NotFoundException("Game with name '" + name + "' not found");
        }
        return game;
    }

    @GetMapping("/games/user/{userId}")
    public List<Game> findByUser(@PathVariable long userId) {
        List<Game> games = gameDao.findByUser(userId);
        if (games.isEmpty()) {
            throw new NotFoundException("No games for user " + userId);
        }
        return games;
    }

    @GetMapping("/games/tag/{tagName}")
    public List<Game> findByTagName(@PathVariable String tagName) {
        List<Game> games = gameDao.findByNameTag(tagName);
        if (games.isEmpty()) {
            throw new NotFoundException("No games with tag " + tagName);
        }
        return games;
    }

    @GetMapping("/games/rating/{minRating}")
    public List<Game> findByRating(@PathVariable double minRating) {
        List<Game> games = gameDao.findByRating(minRating);
        if (games.isEmpty()) {
            throw new NotFoundException("No games with rating >= " + minRating);
        }
        return games;
    }

    // GET /games/search?text=...
    @GetMapping("/games/search")
    public List<Game> search(@RequestParam String text) {
        List<Game> games = gameDao.search(text);
        if (games.isEmpty()) {
            throw new NotFoundException("No games matching: " + text);
        }
        return games;
    }

    // POST { "name": "Nova Najlepisa Hra", "description": "Najlepsia hra", "rate": 10, "create_date": "2025-12-23", "id_autor": 11 }
    @PostMapping("/games")
    @ResponseStatus(HttpStatus.CREATED)
    public Game createGame(@RequestBody Game game) {
        return gameDao.createGame(game);
    }

    // PUT { "id": "?", "name": "Najhorsia Hra", "description": "Najhorsia hra", "rate": 1, "create_date": "2025-12-24", "id_autor": 10 }
    @PutMapping("/games")
    public boolean updateGame(@RequestBody Game game) {
        return gameDao.updateGame(game);
    }

    @DeleteMapping("/games/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGame(@PathVariable long id) {
        if (gameDao.findById(id) == null) {
            throw new NotFoundException("Game with id " + id + " not found");
        }
        gameDao.delete(id);
    }

    // POST /games/score/{id}?delta=...
    @PostMapping("/games/score/{id}")
    public void addScore(@PathVariable long id, @RequestParam int delta) {
        gameDao.addScore(id, delta);
    }

    @GetMapping("/games/author/{id}")
    public long findAuthorId(@PathVariable long id) {
        if (gameDao.findById(id) == null) {
            throw new NotFoundException("Author for game " + id + " not found");
        }

        long authorId = gameDao.findAutorId(id);

        return authorId;
    }
}
