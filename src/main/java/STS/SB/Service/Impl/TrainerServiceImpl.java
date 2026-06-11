package STS.SB.Service.Impl;

import java.util.List;

import org.springframework.stereotype.Service;

import STS.SB.Exception.ResourceNotFound;
import STS.SB.Model.Trainer;
import STS.SB.Repository.TrainerRepository;
import STS.SB.Service.TrainerService;

@Service
public class TrainerServiceImpl implements TrainerService {
	
	private TrainerRepository trainerRepository;

	public TrainerServiceImpl(TrainerRepository trainerRepository) {
		super();
		this.trainerRepository = trainerRepository;
	}

	@Override
	public Trainer saveTrainer(Trainer trainer) {
		return trainerRepository.save(trainer);
	}

	@Override
	public List<Trainer> getAllTrainer() {
		return trainerRepository.findAll();
	}

	@Override
	public Trainer getTrainerById(Integer Id) {
		return trainerRepository.findById(Id).orElseThrow(()-> new ResourceNotFound("Trainer", "Id", Id));
	}

	@Override
	public Trainer updateTrainer(Trainer trainer, Integer Id) {
		Trainer exitTrainer = trainerRepository.findById(Id).orElseThrow(()-> new ResourceNotFound("Trainer", "Id", Id));
		
		exitTrainer.setName(trainer.getName());
		exitTrainer.setDesignation(trainer.getDesignation());
		exitTrainer.setSalary(trainer.getSalary());
		exitTrainer.setCity(trainer.getCity());
		
		trainerRepository.save(exitTrainer);
		return exitTrainer;
	}

	@Override
	public void deleteTrainer(Integer Id) {
		trainerRepository.findById(Id).orElseThrow(()-> new ResourceNotFound("Trainer", "Id", Id));
		trainerRepository.deleteById(Id);
	}
	
	
}
