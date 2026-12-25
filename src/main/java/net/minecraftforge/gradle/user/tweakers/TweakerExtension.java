package net.minecraftforge.gradle.user.tweakers;

import net.minecraftforge.gradle.common.Constants;
import net.minecraftforge.gradle.user.UserBaseExtension;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TweakerExtension extends UserBaseExtension {
    private final List<Object> tweakClasses = new ArrayList<>();
    private Object mainClass = "net.minecraft.launchwrapper.Launch";

    public TweakerExtension(TweakerPlugin plugin) {
        super(plugin);
    }

    /**
     * Backwards-compatible getter.
     * Returns the first configured tweak class.
     */
    public String getTweakClass() {
        return tweakClasses.isEmpty()
                ? null
                : Constants.resolveString(tweakClasses.get(0));
    }

    /**
     * Backwards-compatible setter.
     * Replaces the configured tweak classes.
     */
    public void setTweakClass(Object tweakClass) {
        tweakClasses.clear();

        if (tweakClass != null) {
            tweakClasses.add(tweakClass);
        }
    }

    /**
     * Adds another tweak class.
     */
    public void addTweakClass(Object tweakClass) {
        if (tweakClass != null) {
            tweakClasses.add(tweakClass);
        }
    }

    /**
     * Adds multiple tweak classes.
     */
    public void tweakClasses(Object... tweakClasses) {
        Collections.addAll(this.tweakClasses, tweakClasses);
    }

    /**
     * Returns all resolved tweak classes.
     */
    public List<String> getTweakClasses() {
        List<String> result = new ArrayList<>();

        for (Object tweakClass : tweakClasses) {
            String resolved = Constants.resolveString(tweakClass);

            if (resolved != null && !resolved.isEmpty()) {
                result.add(resolved);
            }
        }

        return result;
    }

    public String getMainClass() {
        return Constants.resolveString(mainClass);
    }

    public void setMainClass(Object mainClass) {
        this.mainClass = mainClass;
    }
}