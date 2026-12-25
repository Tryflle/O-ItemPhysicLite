package xyz.tryfle.oitemphysic.mixin;

import net.minecraft.entity.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import xyz.tryfle.oitemphysic.GroundYawHolder;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin implements GroundYawHolder {

    @Unique
    private float oitemphysic$groundYaw = Float.NaN; // NaN until the item has moved

    @Override
    public float oitemphysic$getGroundYaw() {
        return oitemphysic$groundYaw;
    }

    @Override
    public void oitemphysic$setGroundYaw(float yaw) {
        oitemphysic$groundYaw = yaw;
    }
}
