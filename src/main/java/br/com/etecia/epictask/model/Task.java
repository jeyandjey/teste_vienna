package br.com.etecia.epictask.model;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "posts")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Dados do autor
    private String authorName;
    private String username;
    private String avatar; // url da imagem (pode ser local ou gravada em servidor)

    @Column(length = 1000)
    private String content;

    private int likes = 0;

    private LocalDateTime createdAt = LocalDateTime.now();

    // Construtor de conveniência
    public Task(String content, String authorName, String username, String avatar) {
        this.content = content;
        this.authorName = authorName;
        this.username = username;
        this.avatar = avatar;
        this.likes = 0;
        this.createdAt = LocalDateTime.now();
    }
}
