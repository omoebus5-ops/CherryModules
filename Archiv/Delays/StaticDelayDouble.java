package com.makemoremoney.staticdelaydoubleclass;

import com.makemoremoney.simpledelaydoubleclass.*; 

public class StaticDelayDouble extends SimpleDelayDouble
{
	public StaticDelayDouble(int maxsamples, double sr)
	{
		super(maxsamples, sr);
      roomfactor = 1.0f;
	}
	
   private final float AP_Feedback = 0.7f;

   public double read() 
   { 
      return Buffer[Offset]; 
   }

   public void write(double d) 
   { 
      Buffer[Offset++] = d; 
      if (Offset >= DelaySamples) Offset = 0;
   }

   public double Allpass(double in) 
   {
      double d = read();
      double temp = in - d * AP_Feedback;
      write(temp);
      return d + temp * AP_Feedback;
   }
      
   private void setDelaySamples()
   {
      DelaySamples = (int) (roomfactor * bufferSize);
      DelaySamples = Math.max(MINDELAYSAMPLES, DelaySamples);
      DelaySamples = Math.min(bufferSize - 1, DelaySamples);
      DelayTime = (float) (1000.0f * DelaySamples / Samplerate);
   }
   
   public void newRoomsize(float newroomfactor)
   {
      erase();
      roomfactor = newroomfactor;
      setDelaySamples();
   }
   
   private float roomfactor;
}

/*
class StatischesDelay : public EinfachesDelay<double>
{
    public:
    double FilterHist;
    
    StatischesDelay(int maxsamples, int sr) : EinfachesDelay<double>(maxsamples, sr)
    {
        FilterHist = 0.0f;
        this->SetzeDelaySamples(maxsamples - 1);
    }

    virtual ~StatischesDelay() {};
    
    inline double lesen() 
    { 
        return Puffer[Offset]; 
    };

    inline void schreiben(double d) 
    { 
        Puffer[Offset++] = d; 
        if (UNLIKELY(Offset >= DelaySamples)) Offset = 0;
    };

    inline double prozessiere(const double Eingang) ALWAYS_INLINE
    {
        schreiben(Eingang);
        return lesen();
    };

    inline double Allpass(const double Eingang) ALWAYS_INLINE
    {
        double Gelesen = lesen();
        double Temp = Eingang - Gelesen * AP_Feedback;
        schreiben(add_dc(Temp));
        return Gelesen + Temp * AP_Feedback;
    };

    virtual void SetzeDelaySamples(int Samples)
    {
        Samples = prim(Samples);
        EinfachesDelay<double>::SetzeDelaySamples(Samples);
    };
    
    void SetzeDelayMillisekunden(float Msec)
    {
        int nDelaySamples = fd2i(Msec / 1000.0 * Samplerate);
        this->SetzeDelaySamples(nDelaySamples);
    };

    virtual void SetzeDelayProzent(float Prozent)
    {
        int nDelaySamples = fd2i(Puffergroesse * Prozent);
        this->SetzeDelaySamples(nDelaySamples);
    };
};


DELAYVORLAGEN_H */

