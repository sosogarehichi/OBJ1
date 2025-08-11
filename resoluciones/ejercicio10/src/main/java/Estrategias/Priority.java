package Estrategias;

import ar.edu.unlp.info.oo1.ej10_jobScheduler.*;
import java.util.ArrayList;
import java.util.List;

public class Priority implements Estrategia{
	
	public Priority() {
		
	}
	
	public JobDescription next(List<JobDescription> jobs) {
		JobDescription nextJob = null;
		nextJob = jobs.stream()
                .max((j1,j2) -> Double.compare(j1.getPriority(), j2.getPriority()))
                .orElse(null);
		return nextJob;
	}
	
	public String getType() {
		return "Priority";
	}

}
