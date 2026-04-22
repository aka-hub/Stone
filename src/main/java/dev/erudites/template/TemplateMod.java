package dev.erudites.template;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = TemplateMod.MODID, name = TemplateMod.MODNAME, version = TemplateMod.VERSION)
public class TemplateMod {

    public static final String MODID = "template";
    public static final String MODNAME = "Template Mod";
    public static final String VERSION = "0.1.0";
    public static final Logger LOGGER = LogManager.getLogger(MODNAME);

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
    }
}
