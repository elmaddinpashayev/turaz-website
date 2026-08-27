package az.turaz.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/** Yigim tequimi: hansi mehsul hansi aylar arasinda yigilir (1..12). */
@Getter
@Setter
@Entity
@Table(name = "harvest_windows")
public class HarvestWindow extends BaseEntity {

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "start_month", nullable = false)
    private Integer startMonth = 1;

    @Column(name = "end_month", nullable = false)
    private Integer endMonth = 12;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder = 0;

    /** CSS grid-column: name = startMonth + 1, end = endMonth + 2 (ilk sutun ad ucundur). */
    public int gridStart() {
        return Math.max(1, Math.min(12, startMonth)) + 1;
    }

    public int gridEnd() {
        return Math.max(1, Math.min(12, endMonth)) + 2;
    }
}
