package com.xm666.parcoolskill.compat;

import com.xm666.parcoolskill.skill.handler.DodgeSkillHandler;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import noppes.npcs.api.event.NpcEvent;

public class CustomNpcsHandler {
    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onLivingIncomingDamage(NpcEvent.MeleeAttackEvent event) {
        DodgeSkillHandler.prepareAttack(event.target.getMCEntity(), null);
    }
}
