// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.core.data;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTUtil;
import java.util.UUID;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class Binding implements INBTSerializable<NBTTagCompound>
{
    private UUID uuid;
    private String name;
    
    public Binding(final UUID uuid, final String name) {
        this.uuid = uuid;
        this.name = name;
    }
    
    private Binding() {
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74782_a("id", (NBTBase)NBTUtil.func_186862_a(this.uuid));
        tag.func_74778_a("name", this.name);
        return tag;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.uuid = NBTUtil.func_186860_b(nbt.func_74775_l("id"));
        this.name = nbt.func_74779_i("name");
    }
    
    public UUID getOwnerId() {
        return this.uuid;
    }
    
    public Binding setOwnerId(final UUID uuid) {
        this.uuid = uuid;
        return this;
    }
    
    public String getOwnerName() {
        return this.name;
    }
    
    public Binding setOwnerName(final String name) {
        this.name = name;
        return this;
    }
    
    @Nullable
    public static Binding fromStack(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            return null;
        }
        final NBTBase bindingTag = stack.func_77978_p().func_74781_a("binding");
        if (bindingTag == null || bindingTag.func_74732_a() != 10 || bindingTag.func_82582_d()) {
            return null;
        }
        final Binding binding = new Binding();
        binding.deserializeNBT((NBTTagCompound)bindingTag);
        return binding;
    }
    
    @Override
    public String toString() {
        return "Binding{uuid=" + this.uuid + ", name='" + this.name + '\'' + '}';
    }
}
