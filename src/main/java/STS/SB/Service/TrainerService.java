package STS.SB.Service;

import java.util.List;

import STS.SB.Model.Trainer;

public interface TrainerService {
	
	//Save Trainer
	Trainer saveTrainer(Trainer trainer);
	
	//Get All Trainer Using List
	List<Trainer> getAllTrainer();
	
	//Get Trainer By Using ID
	Trainer getTrainerById(Integer Id);
	
	//Update Trainer Using Id
	Trainer updateTrainer(Trainer trainer,Integer Id);
	
	//Delete Record Nothing Any Return then Use Void
	void deleteTrainer(Integer Id);
}
