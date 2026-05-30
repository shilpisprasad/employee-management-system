import { Text, View, TextInput, TouchableOpacity, ImageBackground, Image, Alert ,ScrollView, KeyboardAvoidingView,Platform} from 'react-native';
import Toast from 'react-native-toast-message'
import { useState } from 'react';
import { styles } from '../styles';   
import { SignUpadmin } from '../api/authApi'; 

export default function SignUp({ navigation }){
    const [name, setname] = useState('') 
    const [contect_no, setcontect_no] = useState('')   
    const [email, setemail] = useState('') 
    const [business_name, setbusiness_name] = useState('')  
  
    const [loading, setLoading] = useState(false)
    const [errors, setErrors] = useState({
    name: '',
    contect_no: '',
    email: '',
    business_name: '',
    err:''
   })

    function isValidForm() {    
    const newErrors = { name: '',
                        contect_no: '',
                        email: '',
                        business_name: '',
                        err:''}
     let isValid = true
    if (contect_no === '')  {
        newErrors.contect_no= 'Please enter phone number';
        isValid = false
    }
    else if (contect_no.length !== 10) {
        newErrors.contect_no= 'Please enter valid 10 digit number';
        isValid = false
    }
    if (email === '') {
        newErrors.email ='Please enter email';
       isValid = false
    }  
    if (name === '') {
        newErrors.name ='Please enter name';
       isValid = false
    }   
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (email === '') {
    newErrors.email = 'Please enter email';
    isValid = false;
    } else if (!emailRegex.test(email)) {
        newErrors.email = 'Please enter valid email format';
        isValid = false;
    }
     if (business_name === '') {
        newErrors.business_name ='Please enter business name';
       isValid = false
    }
    setErrors(newErrors)
    return  isValid
    }

    async function handleSignUp() {
    setErrors({
    name: '',
    contect_no: '',
    email: '',
    business_name: '',
    err: ''
    })
    if(!isValidForm()) 
        return 
    setLoading(true)
    try{
        const msg= await SignUpadmin(name,contect_no,email,business_name)
        Toast.show({type:'success', text1:msg.message, visibilityTime:3000})
        navigation.navigate('LoginScreen')
    }
    catch(e){
        setErrors({...errors, err:e.message})
    }
    setLoading(false)
    }


    return(
        <ImageBackground source={require('../assets/bg.jpg')} style={styles.background} resizeMode="cover">
        <KeyboardAvoidingView style={{ flex: 1 }} behavior={Platform.OS === 'ios' ? 'padding' : 'height'}>
        <ScrollView contentContainerStyle={{ flexGrow: 1 }} keyboardShouldPersistTaps="handled">
         <View style={styles.container}>
         <View style={styles.loginBox1}>
          <Text style={styles.title}>Employee & Project Management</Text>
          <Image source={require('../assets/p1.png')} style={styles.img1} resizeMode="contain" />
            <Text style={styles.normalText}>Name</Text>
             <TextInput style={[styles.input, errors.name !== '' && styles.inputError]} placeholder="Name" placeholderTextColor="#7f8c8d" keyboardType="default"
             value={name}  onChangeText={setname}></TextInput>
                {errors.name != '' &&
                    <Text style={styles.errorText}>{errors.name}</Text>
                }
            <Text style={styles.normalText}>Contect no.</Text>
             <TextInput style={[styles.input ,errors.contect_no != '' && styles.inputError]} placeholder="+91 Enter number" placeholderTextColor="#7f8c8d" keyboardType="numeric"
            maxLength={10} value={contect_no}  onChangeText={setcontect_no}></TextInput>
            {errors.contect_no !== '' &&
                <Text style={styles.errorText}>{errors.contect_no}</Text>
                }
            <Text style={styles.normalText}>Email</Text>
             <TextInput style={[styles.input , errors.email != '' && styles.inputError]} placeholder="Email" placeholderTextColor="#7f8c8d" keyboardType="string"
             value={email}  onChangeText={setemail}></TextInput>
                {errors.email !== '' &&
                <Text style={styles.errorText}>{errors.email}</Text>
                }

            <Text style={styles.normalText}>Business Name</Text>
             <TextInput style={[styles.input , errors.business_name != '' && styles.inputError]} placeholder="Business Name" placeholderTextColor="#7f8c8d" keyboardType="string"
             value={business_name}  onChangeText={setbusiness_name}></TextInput>
                  {errors.business_name !== '' &&
                   <Text style={styles.errorText}>{errors.business_name}</Text>
                    }
        {errors.err !== '' &&
            <Text style={{ color: 'red', marginBottom: 10 }}>{errors.err}</Text>
          }
          
          {/* Button now connected to handleSendOTP function */}
          <TouchableOpacity style={styles.button} onPress={handleSignUp}  disabled={loading}> 
            <Text style={styles.buttonText}>
              {loading ? 'loading...' : 'Sign Up'}
            </Text>
          </TouchableOpacity>

          </View>
          </View>
    </ScrollView>
    </KeyboardAvoidingView>
    </ImageBackground>
    )
}