package com.xm666.parcoolskill;

import com.mojang.logging.LogUtils;
import com.xm666.parcoolskill.compat.CustomNpcsHandler;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(ParCoolSkill.MODID)
public class ParCoolSkill {
    public static final String MODID = "parcoolskill";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ParCoolSkill() {
        if (!ModList.get().isLoaded("customnpcs")) return;

        CustomNpcsHandler.register();
    }
}
