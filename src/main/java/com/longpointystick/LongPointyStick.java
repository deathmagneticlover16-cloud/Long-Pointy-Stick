package com.longpointystick;

import com.longpointystick.content.LpsItems;
import com.longpointystick.recruits.RecruitIdleHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;

@Mod(LongPointyStick.MOD_ID)
public final class LongPointyStick {
    public static final String MOD_ID = "longpointystick";

    public LongPointyStick() {
        LpsItems.INSTANCE.init();
        MinecraftForge.EVENT_BUS.register(RecruitIdleHandler.class);
    }
}
