package br.csi.appspring.app_spring_mvc.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "usuario")
@Schema(description = "Conta de usuário e sua relação com os produtos favoritos")
@Getter
@Setter
@NoArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único do usuário", example = "1")
    private int id;

    @Column(nullable = false, length = 120)
    @Schema(description = "Nome público do usuário", example = "Bruno Machado")
    private String nome;

    @Column(nullable = false, unique = true, length = 180)
    @Schema(description = "Email usado no login", example = "bruno@email.com")
    private String email;

    @Column(name = "senha", nullable = false, length = 100)
    @Schema(description = "Senha codificada da conta", hidden = true)
    private String senha;

    @Enumerated(EnumType.STRING)
    @Column(name = "permissao", nullable = false, length = 20)
    @Schema(description = "Permissão usada para autorização", example = "ROLE_USER")
    private Permissao permissao = Permissao.ROLE_USER;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "favorito",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "produto_id"))
    @Schema(description = "Produtos marcados como favoritos pelo usuário")
    private Set<Produto> produtosFavoritos = new HashSet<>();

    @OneToMany(mappedBy = "autor", fetch = FetchType.LAZY)
    @Schema(description = "Avaliações publicadas pelo usuário")
    private Set<Avaliacao> avaliacoes = new HashSet<>();

    public Usuario(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

}
