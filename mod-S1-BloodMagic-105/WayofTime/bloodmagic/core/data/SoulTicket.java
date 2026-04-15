// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.core.data;

import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.text.ITextComponent;

public class SoulTicket
{
    private static final ITextComponent EMPTY;
    private final ITextComponent description;
    private final int amount;
    
    public SoulTicket(final ITextComponent description, final int amount) {
        this.description = description;
        this.amount = amount;
    }
    
    public SoulTicket(final int amount) {
        this(SoulTicket.EMPTY, amount);
    }
    
    public boolean isSyphon() {
        return this.amount < 0;
    }
    
    public ITextComponent getDescription() {
        return this.description;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public static SoulTicket block(final World world, final BlockPos pos, final int amount) {
        return new SoulTicket((ITextComponent)new TextComponentString("block|" + world.field_73011_w.getDimension() + "|" + pos.func_177986_g()), amount);
    }
    
    public static SoulTicket item(final ItemStack itemStack, final World world, final Entity entity, final int amount) {
        return new SoulTicket((ITextComponent)new TextComponentString("item|" + itemStack.func_77973_b().getRegistryName() + "|" + world.field_73011_w.getDimension() + "|" + entity.getPersistentID()), amount);
    }
    
    public static SoulTicket item(final ItemStack itemStack, final World world, final BlockPos pos, final int amount) {
        return new SoulTicket((ITextComponent)new TextComponentString("item|" + itemStack.func_77973_b().getRegistryName() + "|" + world.field_73011_w.getDimension() + "|" + pos.func_177986_g()), amount);
    }
    
    public static SoulTicket item(final ItemStack itemStack, final int amount) {
        return new SoulTicket((ITextComponent)new TextComponentString("item|" + itemStack.func_77973_b().getRegistryName()), amount);
    }
    
    public static SoulTicket command(final ICommandSender sender, final String command, final int amount) {
        return new SoulTicket((ITextComponent)new TextComponentString("command|" + command + "|" + sender.func_70005_c_()), amount);
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o instanceof SoulTicket && ((SoulTicket)o).getDescription().equals(this.description));
    }
    
    @Override
    public int hashCode() {
        return this.description.hashCode();
    }
    
    static {
        EMPTY = (ITextComponent)new TextComponentString("");
    }
}
