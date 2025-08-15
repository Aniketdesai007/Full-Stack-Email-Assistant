import React, { useState } from 'react'
import Container from '@mui/material/Container';
import Typography from '@mui/material/Typography';
import Box from '@mui/material/Box';
import TextField from '@mui/material/TextField';
import FormControl from '@mui/material/FormControl';
import InputLabel from '@mui/material/InputLabel';
import Select from '@mui/material/Select';
import MenuItem from '@mui/material/MenuItem';
import axios from 'axios';
import Button from '@mui/material/Button';
import CircularProgress from '@mui/material/CircularProgress';
const App = () => {
  const[emailcontent, setEmailContent] = useState('');
  const[tone,SetTone]=useState('');
  const[generatedreply, setGeneratedReply] = useState('');
const[loading, setLoading] = useState(false);
const[error, setError] = useState('');
const handleSubmit = async () => {
    setLoading(true);
    setError('');
    setGeneratedReply('');

    try {
const response=await axios.post('http://localhost:8080/api/email/generate',{emailcontent,tone} );
setGeneratedReply(typeof response.data === 'string' ? response.data : JSON.stringify(response.data));


    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    } 
};

  return (
    <Container maxWidth="md" sx={{py:4}}>
      <Typography variant="h3" component="h1" gutterBottom>
        Email Reply Generator
      </Typography>
<Box sx={{mx: 3}}>
  <TextField fullWidth multiline rows={6}
  variant='outlined'
  label="Original email content"
  value={emailcontent|| ''}
  onChange={(e) => setEmailContent(e.target.value)}
  sx={{mb: 2}}
  />
  <FormControl fullWidth sx={{mb: 2}}>
    <InputLabel>Tone(optional)</InputLabel>
    <Select 
    value={tone||''}
    label={"Tone(optional)"}
    onChange={(e) => SetTone(e.target.value)}
    >
      <MenuItem value="">None</MenuItem>
            <MenuItem value="professional">Professional</MenuItem>
            <MenuItem value="friendly">Friendly</MenuItem>
            <MenuItem value="casual">Casual</MenuItem>
    </Select>
  </FormControl>
  <Button variant='contained' onClick={handleSubmit} disabled={!emailcontent || loading} fullWidth>
    {loading?<CircularProgress size={24} />: 'Generate Reply'}
  </Button>

</Box>
  {error && (
    <Typography color="error" sx={{mb: 2}}>
      {error}
    </Typography>
  )}
  {generatedreply && (
    <Box sx={{mt: 4, p: 2, border: '1px solid #ccc', borderRadius: 2}}>
      <Typography variant="h6" gutterBottom>
        Generated Reply
      </Typography>
     <TextField
        fullWidth
        multiline
        rows={6}
        variant='outlined'
        value={generatedreply||''}
        InputProps={{
          readOnly: true
        }}
      />
      <Button
        variant='outlined'
        color='primary'
        sx={{mt: 2}}
        onClick={() => navigator.clipboard.writeText(generatedreply)}
      >
       Copy to Clipboard
      </Button>
    </Box>
  )}


    </Container>

  )
}

export default App
