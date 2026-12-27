package com.example.mymod;

import org.fogofwarlabs.sc4j.base.log.Logger;
import org.fogofwarlabs.sc4j.engine.mod.*;

/**
 * Represents the mod: the entry class that {@code entry} in {@code sc4j-mod.json} names. Registers the headless task {@code hello}, which logs
 * one line, and the client with its first scene.
 */
public final class MyMod implements Mod {
    /**
     * Creates a {@link MyMod} instance; the runtime creates it through the manifest's entry.
     */
    public MyMod() {
    }

    /**
     * Opens what the mod needs and registers what it adds to the engine. The registration is closed when this method returns.
     *
     * @param context      the settings, storage, logger and paths of the run
     * @param registration receives the mod's registrations
     */
    @Override
    public void load(ModContext context, ModRegistration registration) {
        Logger log = context.getLogger();

        registration.registerHeadlessTask(new HeadlessTask() {
            @Override
            public String getName() {
                return "hello";
            }

            @Override
            public void run(ModRun run, LaunchRequest request) {
                log.info("MOD: headless run of {0}", run.getIdentity());
            }
        });
        registration.registerClient(FirstScene::new);
    }

    /**
     * Releases what {@link #load} opened, in reverse order.
     */
    @Override
    public void close() {
    }
}
