// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail;

import net.minecraft.nbt.NBTBase;
import java.util.Locale;
import forestry.core.utils.PlayerUtil;
import net.minecraft.nbt.NBTTagCompound;
import java.util.UUID;
import org.apache.commons.lang3.StringUtils;
import com.google.common.base.Preconditions;
import forestry.api.mail.EnumAddressee;
import com.mojang.authlib.GameProfile;
import forestry.api.mail.IMailAddress;
import forestry.api.core.INbtWritable;

public class MailAddress implements INbtWritable, IMailAddress
{
    private static final GameProfile invalidGameProfile;
    private final EnumAddressee type;
    private final GameProfile gameProfile;
    
    public MailAddress() {
        this.type = EnumAddressee.PLAYER;
        this.gameProfile = MailAddress.invalidGameProfile;
    }
    
    public MailAddress(final GameProfile gameProfile) {
        Preconditions.checkNotNull((Object)gameProfile, (Object)"gameProfile must not be null");
        this.type = EnumAddressee.PLAYER;
        this.gameProfile = gameProfile;
    }
    
    public MailAddress(final String name) {
        Preconditions.checkNotNull((Object)name, (Object)"name must not be null");
        Preconditions.checkArgument(StringUtils.isNotBlank((CharSequence)name), (Object)"name must not be blank");
        this.type = EnumAddressee.TRADER;
        this.gameProfile = new GameProfile((UUID)null, name);
    }
    
    public MailAddress(final NBTTagCompound nbt) {
        EnumAddressee type = null;
        GameProfile gameProfile = MailAddress.invalidGameProfile;
        if (nbt.func_74764_b("TP")) {
            final String typeName = nbt.func_74779_i("TP");
            type = EnumAddressee.fromString(typeName);
        }
        if (type == null) {
            type = EnumAddressee.PLAYER;
            gameProfile = MailAddress.invalidGameProfile;
        }
        else if (nbt.func_74764_b("profile")) {
            final NBTTagCompound profileTag = nbt.func_74775_l("profile");
            gameProfile = PlayerUtil.readGameProfileFromNBT(profileTag);
            if (gameProfile == null) {
                gameProfile = MailAddress.invalidGameProfile;
            }
        }
        this.type = type;
        this.gameProfile = gameProfile;
    }
    
    @Override
    public EnumAddressee getType() {
        return this.type;
    }
    
    @Override
    public String getName() {
        return this.gameProfile.getName();
    }
    
    @Override
    public boolean isValid() {
        return this.gameProfile.getName() != null && !PlayerUtil.isSameGameProfile(this.gameProfile, MailAddress.invalidGameProfile);
    }
    
    @Override
    public GameProfile getPlayerProfile() {
        if (this.type != EnumAddressee.PLAYER) {
            return MailAddress.invalidGameProfile;
        }
        return this.gameProfile;
    }
    
    @Override
    public int hashCode() {
        return this.gameProfile.getName().hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof MailAddress)) {
            return false;
        }
        final MailAddress address = (MailAddress)o;
        return PlayerUtil.isSameGameProfile(address.gameProfile, this.gameProfile);
    }
    
    @Override
    public String toString() {
        final String name = this.getName().toLowerCase(Locale.ENGLISH);
        if (this.getType() == EnumAddressee.PLAYER) {
            return this.type + "-" + name + '-' + this.gameProfile.getId();
        }
        return this.type + "-" + name;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74778_a("TP", this.type.toString());
        if (this.gameProfile != MailAddress.invalidGameProfile) {
            final NBTTagCompound profileNbt = new NBTTagCompound();
            PlayerUtil.writeGameProfile(profileNbt, this.gameProfile);
            nbttagcompound.func_74782_a("profile", (NBTBase)profileNbt);
        }
        return nbttagcompound;
    }
    
    static {
        invalidGameProfile = new GameProfile(new UUID(0L, 0L), "");
    }
}
