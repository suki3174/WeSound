package wesound.wesound.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wesound.wesound.Entities.Comment;
import wesound.wesound.Repositories.CommentRepo;
import java.util.List;

@Service
public class CommentService implements IServiceComment {

    @Autowired
    private CommentRepo commentRepo;

    @Override
    public Comment addComment(Comment comment) {
        return commentRepo.save(comment);
    }

    @Override
    public void deleteComment(int id) {
        commentRepo.deleteById(id);
    }

    @Override
    public void addLike(int id) {
        Comment comment = commentRepo.findById(id);
        comment.setLikes(comment.getLikes() + 1);
        commentRepo.save(comment);
    }

    @Override
    public void removeLike(int id) {
        Comment comment = commentRepo.findById(id);
        comment.setLikes(comment.getLikes() - 1);
        commentRepo.save(comment);
    }

    @Override
    public List<Comment> getAllComments() {
        return commentRepo.findAll();
    }
}
