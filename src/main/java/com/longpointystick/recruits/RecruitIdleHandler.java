package com.longpointystick.recruits;

import com.longpointystick.content.LpsItems;
import com.talhanation.recruits.entities.AbstractRecruitEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/** Compatibility-only presentation hook; Recruit AI and Epic Knights combat remain authoritative. */
public final class RecruitIdleHandler {
    private static final String IDLE_TICKS = "longpointystick_idle_ticks";
    private static final int IDLE_DELAY = 100;

    @SubscribeEvent
    public static void onLevelTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.level.isClientSide) return;
        event.level.getEntities().getAll().forEach(entity -> {
            if (!(entity instanceof AbstractRecruitEntity recruit) || !recruit.isAlive()) return;
            CompoundTag data = recruit.getPersistentData();
            ItemStack main = recruit.getItemBySlot(EquipmentSlot.MAINHAND);
            ItemStack off = recruit.getItemBySlot(EquipmentSlot.OFFHAND);
            boolean stick = main.is(LpsItems.PIKE.get()) || main.is(LpsItems.SPONTOON.get());
            boolean idle = recruit.getTarget() == null && recruit.getNavigation().isDone()
                    && recruit.getDeltaMovement().horizontalDistanceSqr() < 0.0001D;
            int ticks = idle ? data.getInt(IDLE_TICKS) + 1 : 0;
            data.putInt(IDLE_TICKS, ticks);
            if (stick && idle && ticks >= IDLE_DELAY && off.isEmpty()) {
                recruit.setItemSlot(EquipmentSlot.OFFHAND, main.copy());
                recruit.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
                recruit.getInventory().setItem(recruit.getInventorySlotIndex(EquipmentSlot.OFFHAND), main.copy());
                recruit.getInventory().setItem(recruit.getInventorySlotIndex(EquipmentSlot.MAINHAND), ItemStack.EMPTY);
                data.putInt(IDLE_TICKS, 0);
            }
        });
    }

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent event) {
        if (!(event.getEntity() instanceof AbstractHorse horse) || horse.level().isClientSide) return;
        if (!(event.getSource().getEntity() instanceof LivingEntity attacker)) return;
        ItemStack main = attacker.getMainHandItem();
        ItemStack off = attacker.getOffhandItem();
        if (main.is(LpsItems.PIKE.get()) || main.is(LpsItems.SPONTOON.get())
                || off.is(LpsItems.PIKE.get()) || off.is(LpsItems.SPONTOON.get())) {
            horse.kill();
        }
    }

    private RecruitIdleHandler() {}
}
