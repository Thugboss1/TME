// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

public class ClearWater
{
    public static void updateWaterOpacity(final bid settings, final amu world) {
        if (settings != null) {
            int opacity = 3;
            if (settings.ofClearWater) {
                opacity = 1;
            }
            aom.setLightOpacity((aow)aox.j, opacity);
            aom.setLightOpacity((aow)aox.i, opacity);
        }
        if (world == null) {
            return;
        }
        final axr cp = world.B();
        if (cp == null) {
            return;
        }
        final vg rve = Config.getMinecraft().aa();
        if (rve == null) {
            return;
        }
        final int cViewX = (int)rve.p / 16;
        final int cViewZ = (int)rve.r / 16;
        final int cXMin = cViewX - 512;
        final int cXMax = cViewX + 512;
        final int cZMin = cViewZ - 512;
        final int cZMax = cViewZ + 512;
        int countUpdated = 0;
        for (int cx = cXMin; cx < cXMax; ++cx) {
            for (int cz = cZMin; cz < cZMax; ++cz) {
                final axw c = cp.a(cx, cz);
                if (c != null) {
                    if (!(c instanceof axt)) {
                        final int x0 = cx << 4;
                        final int z0 = cz << 4;
                        final int x2 = x0 + 16;
                        final int z2 = z0 + 16;
                        final BlockPosM posXZ = new BlockPosM(0, 0, 0);
                        final BlockPosM posXYZ = new BlockPosM(0, 0, 0);
                        for (int x3 = x0; x3 < x2; ++x3) {
                            for (int z3 = z0; z3 < z2; ++z3) {
                                posXZ.setXyz(x3, 0, z3);
                                final et posH = world.p((et)posXZ);
                                for (int y = 0; y < posH.q(); ++y) {
                                    posXYZ.setXyz(x3, y, z3);
                                    final awt bs = world.o((et)posXYZ);
                                    if (bs.a() == bcz.h) {
                                        world.a(x3, z3, posXYZ.q(), posH.q());
                                        ++countUpdated;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (countUpdated > 0) {
            String threadName = "server";
            if (Config.isMinecraftThread()) {
                threadName = "client";
            }
            Config.dbg("ClearWater (" + threadName + ") relighted " + countUpdated + " chunks");
        }
    }
}
