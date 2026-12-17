package entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.util.Objects;

@Entity
@Table(name = "points")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Setter
public class Point {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "points_id_seq")
    @SequenceGenerator(name = "points_id_seq", sequenceName = "points_id_seq", allocationSize = 50)
    @Column(name = "points_id")
    private Long id;

    private long x;
    private double y;
    private long r;
    private boolean hit;

    @Embedded
    private BaseEntity baseEntity = new BaseEntity();

    @Override
    public boolean equals(Object o){
        if (o==null || Hibernate.getClass(this)!=Hibernate.getClass(o)) return false;
        Point point = (Point) o;
        return Objects.equals(id, point.id);
    }

    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
}
