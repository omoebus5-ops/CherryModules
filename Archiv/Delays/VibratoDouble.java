package com.makemoremoney.vibratodoubleclass;

public class VibratoDouble
{

	public final int CHORUSBUFFERLENGTH	= 0x0400;
	final int CHORUSBUFFERMASK		      = 0x03FF;

	final int Basedelay = (CHORUSBUFFERLENGTH) >> 1;

	public VibratoDouble()
	{
		Readpointer = Writepointer = 0;
		Delay = alpha = omAlpha = 0.0;
		for (int i = 0; i < CHORUSBUFFERLENGTH; i++)
		{
			Delaybuffer[i] = 0.0;
		}
		Coef = 0.0005f;
		update(1.0f);	
   }

	private void update(float t)
	{
		_base       	= Basedelay * t;
		_variable      = _base * 0.9f;
	}
	
   public void set_ReadPosition(double d)
	{
		Readpointer  = (int) Math.floor(d);           	// integer part
		Readpointer &= CHORUSBUFFERMASK;
		alpha       = d - (double) (Readpointer);       // fractional part
		omAlpha     = 1.0f - alpha;
	}

   public void set_Delay(double d)
	{
		double Readindex = (double) (Writepointer) - d; // read chases write
		Delay = d;
		while (Readindex < 0.0f) Readindex += (double) CHORUSBUFFERLENGTH;
		set_ReadPosition(Readindex);
	}
    
	public void set_Delay_filtered(double d)
	{
		double ndel = Delay + (d - Delay) * Coef;
		set_Delay(ndel);
	}
	
	private double hermite1(double x, double y0, double y1, double y2, double y3)
	{
		// 4-point, 3rd-order Hermite (x-form)
		double c0 = y1;
		double c1 = 0.5 * (y2 - y0);
		double c2 = y0 - 2.5 * y1 + 2.0 * y2 - 0.5 * y3;
		double c3 = 1.5 * (y1 - y2) + 0.5 * (y3 - y0);
		return ((c3 * x + c2) * x + c1) * x + c0;
	}
		
	public double processSampleCubic(double d)
	{
		Delaybuffer[Writepointer++] = d;
		Writepointer &= CHORUSBUFFERMASK;
		Readpointer--; Readpointer &= CHORUSBUFFERMASK;
		double L1 = Delaybuffer[Readpointer++];
		Readpointer &= CHORUSBUFFERMASK;
		double L0 = Delaybuffer[Readpointer++];
		Readpointer &= CHORUSBUFFERMASK;
		double H0 = Delaybuffer[Readpointer++];
		Readpointer &= CHORUSBUFFERMASK;
		double H1 = Delaybuffer[Readpointer];
		d = hermite1(alpha, L1, L0, H0, H1);
		return d;
	}
	
	private float _base;
	private float _variable;

	public double[] Delaybuffer = new double[CHORUSBUFFERLENGTH];
	public double alpha, omAlpha;
	public int Readpointer;
	public int Writepointer;
	public double Delay;
   public float Coef;
}

/*


#define CHORUSPUFFERLAENGE      0x0400
#define CHORUSPUFFERMASKE       0x03FF

static const int Basisdelay = (CHORUSPUFFERLAENGE) >> 1;

class VorlageChorusDelay
{
    private:
    float _basis;
    float _variabel;

    double Delaypuffer[CHORUSPUFFERLAENGE];
    double alpha, omAlpha;
    int Lesezeiger, Schreibzeiger;
    double Delay;
    float Coef;

    public:
    VorlageChorusDelay()
    {
        Lesezeiger = Schreibzeiger = 0;
        Delay = alpha = omAlpha = 0.0;
        for (int i = 0; i < CHORUSPUFFERLAENGE; i++)
        {
            Delaypuffer[i] = 0.0;
        }
        Coef = 0.0005f;
        aktualisiere(1.0f);
    };

    ~VorlageChorusDelay() {};
    
    void SetzeTiefe(float Tiefe)
    {
        aktualisiere(Tiefe);
    };

    void aktualisiere(float t)
    {
        _basis          = Basisdelay * t;
        _variabel       = _basis * 0.9f;
    }

    inline void setze_Leseposition(double d) ALWAYS_INLINE
    {
        Lesezeiger  = ffloor(d);                    // integer part
        Lesezeiger &= CHORUSPUFFERMASKE;
        alpha       = d - fi2d(Lesezeiger);         // fractional part
        omAlpha     = 1.0f - alpha;
    };

    inline void setze_Delay(double d) ALWAYS_INLINE
    {
        double Leseindex = fi2d(Schreibzeiger) - d; // read chases write
        Delay = d;
        while (Leseindex < 0.0f) Leseindex += (double) CHORUSPUFFERLAENGE;
        setze_Leseposition(Leseindex);
    };

    inline void setze_Delay_gefiltert(double d) ALWAYS_INLINE
    {
    	const double ndel = Delay + (d - Delay) * Coef;
        setze_Delay(ndel);
    };

    inline void setze_Delayanteil_gefiltert(double d) ALWAYS_INLINE
    {
        setze_Delay_gefiltert(_basis + d * _variabel);
    };
    
    double ermittle_Delay() { return Delay; };

    inline double prozessiereSample(double d) ALWAYS_INLINE
    {
        Delaypuffer[Schreibzeiger++] = add_dc(d);
        Schreibzeiger &= CHORUSPUFFERMASKE;
        d = Delaypuffer[Lesezeiger++] * omAlpha;
        Lesezeiger &= CHORUSPUFFERMASKE;
        d += Delaypuffer[Lesezeiger] * alpha;
        return d;
    };

    inline double prozessiereSampleSpline3(double d) ALWAYS_INLINE
    {
        Delaypuffer[Schreibzeiger++] = add_dc(d);
        Schreibzeiger &= CHORUSPUFFERMASKE;
        Lesezeiger--; Lesezeiger &= CHORUSPUFFERMASKE;
        double L1 = Delaypuffer[Lesezeiger++];
        Lesezeiger &= CHORUSPUFFERMASKE;
        double L0 = Delaypuffer[Lesezeiger++];
        Lesezeiger &= CHORUSPUFFERMASKE;
        double H0 = Delaypuffer[Lesezeiger++];
        Lesezeiger &= CHORUSPUFFERMASKE;
        double H1 = Delaypuffer[Lesezeiger];
        d = ThirdInterp(alpha, L1, L0, H0, H1);
        return d;
    };

    inline double prozessiereSampleKubisch(double d) ALWAYS_INLINE
    {
        Delaypuffer[Schreibzeiger++] = add_dc(d);
        Schreibzeiger &= CHORUSPUFFERMASKE;
        Lesezeiger--; Lesezeiger &= CHORUSPUFFERMASKE;
        double L1 = Delaypuffer[Lesezeiger++];
        Lesezeiger &= CHORUSPUFFERMASKE;
        double L0 = Delaypuffer[Lesezeiger++];
        Lesezeiger &= CHORUSPUFFERMASKE;
        double H0 = Delaypuffer[Lesezeiger++];
        Lesezeiger &= CHORUSPUFFERMASKE;
        double H1 = Delaypuffer[Lesezeiger];
        d = hermite1(alpha, L1, L0, H0, H1);
        return d;
    };

    inline void verschiebe_Leseposition(double d) ALWAYS_INLINE
    {
        double aktuelle_Leseposition = fi2d(Lesezeiger) + alpha;
        setze_Leseposition(aktuelle_Leseposition + d);
    };
};


*/

