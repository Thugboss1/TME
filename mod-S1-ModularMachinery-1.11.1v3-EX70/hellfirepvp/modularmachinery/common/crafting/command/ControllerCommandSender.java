// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.command;

import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import hellfirepvp.modularmachinery.common.tiles.TileMachineController;
import net.minecraft.command.ICommandSender;

public class ControllerCommandSender implements ICommandSender
{
    private final TileMachineController controller;
    
    public ControllerCommandSender(final TileMachineController controller) {
        this.controller = controller;
    }
    
    public String func_70005_c_() {
        return "@[MM-Controller]";
    }
    
    public BlockPos func_180425_c() {
        return this.controller.func_174877_v();
    }
    
    public Vec3d func_174791_d() {
        return new Vec3d((Vec3i)this.controller.func_174877_v());
    }
    
    public boolean func_70003_b(final int permLevel, final String commandName) {
        return permLevel <= 2;
    }
    
    public World func_130014_f_() {
        return this.controller.func_145831_w();
    }
    
    @Nullable
    public MinecraftServer func_184102_h() {
        return this.controller.func_145831_w().func_73046_m();
    }
}
