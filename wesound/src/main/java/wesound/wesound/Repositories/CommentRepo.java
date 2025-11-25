package wesound.wesound.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import wesound.wesound.Entities.Comment;


public interface CommentRepo extends JpaRepository<Comment,Integer> {
Comment  findById(int id);
}
