package Estrategias;

import java.util.List;

import ar.edu.unlp.info.oo1.ej10_jobScheduler.Estrategia;
import ar.edu.unlp.info.oo1.ej10_jobScheduler.JobDescription;

public class Effort implements Estrategia {
	
	public Effort() {
		
	}

	public JobDescription next(List<JobDescription> jobs) {
		JobDescription nextJob = null;
		nextJob = jobs.stream()
                .max((j1,j2) -> Double.compare(j1.getEffort(), j2.getEffort()))
                .orElse(null);
		return nextJob;
	}
	
	public String getType() {
		return "Effort";
	}
	
}
