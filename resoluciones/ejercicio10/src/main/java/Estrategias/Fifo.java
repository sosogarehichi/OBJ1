package Estrategias;
import ar.edu.unlp.info.oo1.ej10_jobScheduler.*;
import java.util.ArrayList;
import java.util.List;

public class Fifo implements Estrategia{
	
	public Fifo () {
		
	}
	
	public JobDescription next(List<JobDescription> jobs) {
		JobDescription nextJob = null;
		nextJob = jobs.get(0);
		return nextJob;
	}
	
	public String getType() {
		return "FIFO";
	}
}
