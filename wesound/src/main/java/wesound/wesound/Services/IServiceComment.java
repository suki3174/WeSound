package wesound.wesound.Services;

import java.util.List;

import wesound.wesound.Entities.Comment;

public interface IServiceComment {
    Comment addComment(Comment comment);
    void deleteComment(int id);
    void addLike(int id);
    void removeLike(int id);
    List<Comment> getAllComments();
    

}
