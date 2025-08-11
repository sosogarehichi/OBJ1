package ar.edu.unlp.info.oo1.ej10_jobScheduler;


import java.util.ArrayList;
import java.util.List;

import Estrategias.Priority;

public class JobScheduler {
    protected List<JobDescription> jobs;
    protected Estrategia strategy;

    public JobScheduler () {
        this.jobs = new ArrayList<>();
        this.strategy = null;
    }

    public void schedule(JobDescription job) {
        this.jobs.add(job);
    }

    public void unschedule(JobDescription job) {
        if (job != null) {
            this.jobs.remove(job);
        }
    }

    // devuelve el String con el type
    // de la strategy
    public String getStrategy() {
        return this.strategy.getType(); 
    }

    public List<JobDescription> getJobs(){
        return jobs;
    }
    
    // cambiar de clase
    public void setStrategy(Estrategia strat) {
        this.strategy = strat;
    }

    public JobDescription next() {
        JobDescription nextJob = null;
        nextJob = this.strategy.next(jobs);
        this.unschedule(nextJob);
        return nextJob;
    }

}
