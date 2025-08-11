package Estrategias;

import ar.edu.unlp.info.oo1.ej10_jobScheduler.*;
import java.util.ArrayList;
import java.util.List;

public class Lifo implements Estrategia{
	
	public Lifo() {
		
	}

	public JobDescription next(List<JobDescription> jobs) {
		JobDescription nextJob = null;
		nextJob = jobs.get(jobs.size()-1);
		return nextJob;
	}
	
	public String getType() {
		return "LIFO";
	}
}
