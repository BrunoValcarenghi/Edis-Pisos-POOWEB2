package br.csi.appspring.app_spring_mvc.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "produto")
@Schema(description = "Piso disponível no catálogo")
@Getter
@Setter
@NoArgsConstructor
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador do produto", example = "1")
    private int id;

    @Column(nullable = false, length = 100)
    @Schema(description = "Marca do piso", example = "Eucafloor")
    private String marca;

    @Column(nullable = false, length = 120, unique = true)
    @Schema(description = "Modelo do piso", example = "Click")
    private String modelo;

    @ManyToMany(mappedBy = "produtosFavoritos", fetch = FetchType.LAZY)
    @Schema(description = "Usuários que favoritaram o produto")
    private Set<Usuario> usuariosQueFavoritaram = new HashSet<>();

    public Produto(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }
}
