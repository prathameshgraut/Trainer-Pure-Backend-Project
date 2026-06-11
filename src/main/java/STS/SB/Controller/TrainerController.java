package STS.SB.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import STS.SB.Model.Trainer;
import STS.SB.Service.TrainerService;

@RestController
@RequestMapping("api/trainer")
@CrossOrigin("*")
public class TrainerController {
	
	private TrainerService trainerService;

	public TrainerController(TrainerService trainerService) {
		super();
		this.trainerService = trainerService;
	}
	
	@PostMapping
	public ResponseEntity<Trainer> saveTrainer(@RequestBody Trainer trainer){
		return new ResponseEntity<Trainer>(trainerService.saveTrainer(trainer),HttpStatus.CREATED);
	}
	
	@GetMapping
	public List<Trainer> getAllTrainer(){
		return trainerService.getAllTrainer();
	}
	
	@GetMapping("{Id}")
	public ResponseEntity<Trainer> getAllTrainerById(@PathVariable("Id") Integer Id){
		return new ResponseEntity<Trainer>(trainerService.getTrainerById(Id),HttpStatus.OK);
	}
	
	@PutMapping("{Id}")
	public ResponseEntity<Trainer> updateTrainer(@PathVariable("Id") Integer trainerId,@RequestBody Trainer trainer){
		return new ResponseEntity<Trainer>(trainerService.updateTrainer(trainer, trainerId),HttpStatus.OK);
	}
	
	@DeleteMapping("{Id}")
	public ResponseEntity<String> deleteTrainer(@PathVariable("Id") Integer Id){
		trainerService.deleteTrainer(Id);
		return new ResponseEntity<String>("Deleted Trainer Successfully....!",HttpStatus.OK);
	}
}
