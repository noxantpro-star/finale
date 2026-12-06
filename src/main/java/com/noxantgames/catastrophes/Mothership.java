package com.noxantgames.catastrophes;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Vaisseau-mère : rayon tracteur qui aspire tout vers le ciel, puis explosion. */
public final class Mothership extends Disaster {
    static final int[] RB = {6, 9, 12, 16, 20};

    public Mothership(Ctx c) {
        super(c);
        announce("§a👽 Mothership detected — level " + lvl);
    }

    @Override
    public void tick() {
        int rb = RB[lvl - 1];
        double top = pos.getY() + 90;
        if (age >= 60 && age < 260) {
            AABB bb = new AABB(cx - rb, pos.getY() - 10, cz - rb, cx + rb, top, cz + rb);
            for (Entity e : level.getEntities((Entity) null, bb, en -> !en.isSpectator())) {
                double dx = e.getX() - cx, dz = e.getZ() - cz;
                if (dx * dx + dz * dz > rb * rb) continue;
                Vec3 v = e.getDeltaMovement();
                e.setDeltaMovement(-dx * 0.02, Math.min(0.5, v.y + 0.12), -dz * 0.02);
                e.hurtMarked = true;
                e.fallDistance = 0;
            }
        }
        if (age == 260) {
            Vec3 c = new Vec3(cx, pos.getY(), cz);
            level.explode(null, cx, pos.getY() + 1, cz, 4f + lvl * 1.4f, true, DisasterManager.mode());
            DisasterManager.carve(level, pos.getX(), pos.getY(), pos.getZ(), (int) (rb * 0.9), 0.5);
            Fx.damage(level, c, rb * 3, 40 + lvl * 15, 2.5);
            Fx.damage(level, new Vec3(cx, top, cz), rb * 2.5, 60, 0);
            Fx.sound(level, cx, pos.getY(), cz, SoundEvents.LIGHTNING_BOLT_THUNDER, 150f, 0.5f);
        }
    }

    @Override public boolean finished() { return age >= 330; }
    @Override public int fxType() { return 8; }
}
