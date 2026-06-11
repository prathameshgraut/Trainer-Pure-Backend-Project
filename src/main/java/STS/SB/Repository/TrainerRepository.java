package STS.SB.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import STS.SB.Model.Trainer;

@Repository
public interface TrainerRepository extends JpaRepository<Trainer, Integer>{

}
