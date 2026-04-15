// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines;

import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.machines.render.RenderTESRMachine;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import binnie.core.proxy.IBinnieProxy;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import binnie.core.AbstractMod;
import binnie.core.BinnieCore;
import java.util.Set;
import forestry.api.core.INbtReadable;
import forestry.api.core.INbtWritable;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Map;
import binnie.core.machines.inventory.ValidatorSprite;
import binnie.core.ManagerBase;

public class ManagerMachine extends ManagerBase
{
    private static ValidatorSprite spriteBee;
    private static ValidatorSprite spriteFrame;
    private static ValidatorSprite spriteCircuit;
    private static ValidatorSprite spriteBlock;
    private final Map<Class<?>, Class<?>[]> componentInterfaceMap;
    private final Map<String, MachineGroup> machineGroups;
    private int nextNetworkID;
    
    public ManagerMachine() {
        this.componentInterfaceMap = new HashMap<Class<?>, Class<?>[]>();
        this.machineGroups = new HashMap<String, MachineGroup>();
        this.nextNetworkID = 0;
    }
    
    public static ValidatorSprite getSpriteBee() {
        return ManagerMachine.spriteBee;
    }
    
    public static ValidatorSprite getSpriteFrame() {
        return ManagerMachine.spriteFrame;
    }
    
    public static ValidatorSprite getSpriteCircuit() {
        return ManagerMachine.spriteCircuit;
    }
    
    public static ValidatorSprite getSpriteBlock() {
        return ManagerMachine.spriteBlock;
    }
    
    public void registerMachineGroup(final MachineGroup group) {
        this.machineGroups.put(group.getUID(), group);
    }
    
    public MachineGroup getGroup(final String name) {
        return this.machineGroups.get(name);
    }
    
    public MachinePackage getPackage(final String group, final String name) {
        final MachineGroup machineGroup = this.getGroup(group);
        return (machineGroup == null) ? null : machineGroup.getPackage(name);
    }
    
    private void registerComponentClass(final Class<? extends MachineComponent> component) {
        if (this.componentInterfaceMap.containsKey(component)) {
            return;
        }
        final Set<Class<?>> interfaces = new HashSet<Class<?>>();
        for (Class<?> currentClass = component; currentClass != null; currentClass = currentClass.getSuperclass()) {
            Collections.addAll(interfaces, currentClass.getInterfaces());
        }
        interfaces.remove(INbtWritable.class);
        interfaces.remove(INbtReadable.class);
        this.componentInterfaceMap.put(component, interfaces.toArray(new Class[0]));
        final int networkID = this.nextNetworkID++;
    }
    
    @Override
    public void preInit() {
        ManagerMachine.spriteBee = new ValidatorSprite(BinnieCore.getInstance(), "validator/bee.0", "validator/bee.1");
        ManagerMachine.spriteFrame = new ValidatorSprite(BinnieCore.getInstance(), "validator/frame.0", "validator/frame.1");
        ManagerMachine.spriteCircuit = new ValidatorSprite(BinnieCore.getInstance(), "validator/circuit.0", "validator/circuit.1");
        ManagerMachine.spriteBlock = new ValidatorSprite(BinnieCore.getInstance(), "validator/block.0", "validator/block.1");
    }
    
    @Override
    public void postInit() {
        final Object rendererMachine = null;
        BinnieCore.getBinnieProxy().registerTileEntity(TileEntityMachine.class, new ResourceLocation("binniecore:tile.machine"));
        BinnieCore.getBinnieProxy().registerTileEntity(TileEntityTESRMachine.class, new ResourceLocation("binniecore:tile.machine.tesr"), (IBinnieProxy.ClientSupplier<net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer<TileEntity>>)new IBinnieProxy.ClientSupplier<TileEntitySpecialRenderer<TileEntityTESRMachine>>() {
            @SideOnly(Side.CLIENT)
            @Override
            public TileEntitySpecialRenderer<TileEntityTESRMachine> get() {
                return new RenderTESRMachine();
            }
        });
    }
    
    @Nullable
    public Class<?>[] getComponentInterfaces(final Class<? extends MachineComponent> clss) {
        if (!this.componentInterfaceMap.containsKey(clss)) {
            this.registerComponentClass(clss);
        }
        return this.componentInterfaceMap.get(clss);
    }
}
