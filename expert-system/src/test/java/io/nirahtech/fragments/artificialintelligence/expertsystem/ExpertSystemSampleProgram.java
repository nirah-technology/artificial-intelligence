package io.nirahtech.fragments.artificialintelligence.expertsystem;

import io.nirahtech.fragments.artificialintelligence.expertsystem.utils.Log;

public class ExpertSystemSampleProgram {

    private static final Log LOGGER = Log.getLogger(ExpertSystemSampleProgram.class);

    public static void main(String[] args) {
        ExpertSystemSampleProgram app = new ExpertSystemSampleProgram();
        app.run();
    }

    public void run() {
        ExpertSystem expertSystem = ExpertSystem.newInstance();
        expertSystem.resolve(null);
    }

}
