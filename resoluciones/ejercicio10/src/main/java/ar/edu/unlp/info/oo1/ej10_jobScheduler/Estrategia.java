package ar.edu.unlp.info.oo1.ej10_jobScheduler;

import java.util.ArrayList;
import java.util.List;

public interface Estrategia {
	
	
	public JobDescription next(List<JobDescription> jobs);
	
	public String getType(); 
}
