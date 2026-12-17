package com.example.mymod;

import org.fogofwarlabs.sc4j.base.log.Logger;
import org.fogofwarlabs.sc4j.engine.mod.Mod;
import org.fogofwarlabs.sc4j.engine.mod.ModContext;
import org.fogofwarlabs.sc4j.engine.mod.ModRegistration;

/**
 * Represents the mod: the entry class that {@code entry} in {@code sc4j-mod.json} names. Registers a headless runner that logs one line and
 * the first scene of the client.
 */
public final class MyMod implements Mod {
    private Logger logger;

    /**
     * Creates a {@link MyMod} instance; the runtime creates it through the manifest's entry.
     */
    public MyMod() {
        this.logger = null;
    }

    /**
     * Opens and validates what the mod needs, such as external data and its version.
     *
     * @param context the settings, storage, logger and paths of the run
     */
    @Override
    public void initialize(ModContext context) {
        this.logger = context.getLogger();
    }

    /**
     * Registers what the mod adds to the engine. The registration is closed when this method returns.
     *
     * @param registration receives the mod's registrations
     */
    @Override
    public void register(ModRegistration registration) {
        Logger log = this.logger;

        registration.registerHeadlessRunner(launch -> log.info("MOD: headless run of {0}", launch.getIdentity()));
        registration.registerFirstScene(FirstScene::new);
    }

    /**
     * Releases what {@link #initialize} opened, in reverse order.
     */
    @Override
    public void close() {
        this.logger = null;
    }
}
