// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.session.SessionManager;
import com.sk89q.worldedit.WorldEdit;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.client.Minecraft;

public class u
{
    @SubscribeEvent
    public void a(final cs cmdArgs) {
        if (!b.l) {
            return;
        }
        if (!cg.a) {
            return;
        }
        ct selection = cg.U();
        ci cmd = null;
        switch (u$1.a[cq.a(cmdArgs.a()).ordinal()]) {
            case 1: {
                cmd = new cj(cmdArgs);
                break;
            }
            case 2: {
                cmd = new ck(cmdArgs);
                break;
            }
            case 3: {
                cmd = new cl(cmdArgs);
                break;
            }
            case 4: {
                cmd = new cm(cmdArgs);
                break;
            }
            case 5: {
                cmd = new cn(cmdArgs);
                break;
            }
            case 6: {
                cmd = new co(cmdArgs);
                break;
            }
            case 7: {
                cmd = new cp(cmdArgs);
                break;
            }
            case 8: {
                cmd = new cr(cmdArgs);
                break;
            }
            default: {
                cmd = null;
                return;
            }
        }
        if (cmd == null) {
            cB.b("Command " + cmdArgs.a() + " not supported");
            return;
        }
        try {
            cmd.c();
            if (cmd.a() == cq.SELECTION) {
                final cp cmdSel = (cp)cmd;
                switch (u$1.b[cmdSel.d().ordinal()]) {
                    case 1: {
                        selection = new cu();
                        break;
                    }
                    case 2: {
                        selection = new cx();
                        break;
                    }
                    case 3: {
                        selection = new cw();
                        break;
                    }
                    case 4: {
                        selection = new cv();
                        break;
                    }
                    case 5: {
                        selection = new cy();
                        break;
                    }
                }
            }
            if (selection != null) {
                selection.a(cmd);
            }
            if (selection == null && cmd.a() != cq.SELECTION) {
                cA.e();
            }
            if (Minecraft.func_71410_x().func_71356_B() && Loader.isModLoaded("worldedit")) {
                final SessionManager sessions = WorldEdit.getInstance().getSessionManager();
                final LocalSession local = sessions.findByName(Minecraft.func_71410_x().field_71439_g.func_70005_c_());
                if (local != null) {
                    local.setCUISupport(true);
                    local.setCUIVersion(3);
                }
            }
            cg.a(selection);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
}
