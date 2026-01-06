package com.blogapi.service;

import com.blogapi.dto.CommentDTO;
import com.blogapi.entity.Comment;
import com.blogapi.entity.Post;
import com.blogapi.exception.ResourceNotFoundException;
import com.blogapi.repository.CommentRepository;
import com.blogapi.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {
    private static final Logger logger = LoggerFactory.getLogger(CommentService.class);

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    public CommentService(CommentRepository commentRepository, PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
    }

    public CommentDTO createComment(CommentDTO commentDTO) {
        logger.info("Creating comment for post ID: {}", commentDTO.getPostId());
        
        Post post = postRepository.findById(commentDTO.getPostId())
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", commentDTO.getPostId()));

        Comment comment = new Comment();
        comment.setBody(commentDTO.getBody());
        comment.setAuthorName(commentDTO.getAuthorName());
        comment.setPost(post);

        Comment savedComment = commentRepository.save(comment);
        return mapToDTO(savedComment);
    }

    public List<CommentDTO> getCommentsByPostId(Long postId) {
        logger.info("Fetching comments for post ID: {}", postId);
        return commentRepository.findByPostId(postId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public void deleteComment(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comment", "id", id));
        commentRepository.delete(comment);
    }

    private CommentDTO mapToDTO(Comment comment) {
        CommentDTO dto = new CommentDTO();
        dto.setId(comment.getId());
        dto.setBody(comment.getBody());
        dto.setAuthorName(comment.getAuthorName());
        dto.setPostId(comment.getPost().getId());
        return dto;
    }
}