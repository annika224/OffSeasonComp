package frc.robot;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.GravityTypeValue;

import com.ctre.phoenix6.signals.NeutralModeValue;

public class Configs {
    public static final class ShooterConfigs {
    // Left Shooter Kraken x60
    public static final TalonFXConfiguration SHOOTER_TALON_FX_CONFIGURATION = new TalonFXConfiguration();

    /* 
      ***********************************************
      **  LEFT SHOOTER KRAKEN x60 CONFIGURATIONS  **
      ***********************************************
      */
    static{
      SHOOTER_TALON_FX_CONFIGURATION.ClosedLoopRamps.DutyCycleClosedLoopRampPeriod = 0.05;
      SHOOTER_TALON_FX_CONFIGURATION.MotorOutput.PeakForwardDutyCycle = 0.95;
      SHOOTER_TALON_FX_CONFIGURATION.MotorOutput.PeakReverseDutyCycle = -0.95;
      SHOOTER_TALON_FX_CONFIGURATION.MotorOutput.NeutralMode = NeutralModeValue.Coast;
      SHOOTER_TALON_FX_CONFIGURATION.CurrentLimits.SupplyCurrentLimit = 60;
    }
  }
}
