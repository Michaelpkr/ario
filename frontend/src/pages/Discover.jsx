import { Link as RouterLink } from 'react-router-dom'
import {
    Button,
    Box,
    Card,
    CardContent,
    CardActionArea,
    Container,
    Typography,
    TextField,
    Divider,
} from '@mui/material'
import {useState} from "react";

export default function Discover() {

    const [artists, setArtists] = useState([])
    const [loading, setLoading] = useState(false)
    const [artistQuery, setArtistQuery] = useState("")

    async function getIndividualArtist() {
        setLoading(true)
        const response = await fetch(`https://discog-production.up.railway.app/api/artists/artist?query=${artistQuery}`)
        const data = await response.json()
        setArtists([data])
        setLoading(false)
        setArtistQuery("")
    }

    return (
        <Container maxWidth="md" sx={{ py: 6 }}>
            <Typography variant="h3" fontWeight={600} gutterBottom>
                Discover New Artists
            </Typography>
            <Divider sx={{ mb: 4 }} />

            <Box>
                <TextField
                onChange={(e) => setArtistQuery(e.target.value)}
                value={artistQuery}
                placeholder="Search for an individual artist"
                variant="outlined"
                fullWidth={true}
                />
                <Button onClick={getIndividualArtist}>Search</Button>
            </Box>

            <Divider sx={{ m: 4 }} />

            {loading && <Typography sx={{ mt: 3 }}>Loading...</Typography>}

            <Box sx={{ display: 'flex', flexWrap: 'wrap', gap: 3, mt: 3 }}>
                {artists.map((artist) => (
                    <Card key={artist.uuid} sx={{ width: 160 }}>
                        <a href={artist.appUrl} target="_blank" rel="noreferrer" style={{ display: 'block', cursor: 'pointer' }}>
                            <img alt={artist.name} src={artist.imageUrl} width="160" style={{ display: 'block' }} />
                        </a>
                        <CardContent>
                            <Typography variant="h6" fontSize={14}>{artist.name}</Typography>
                            {/* TODO: Step 5 — Display followerCount here once the backend sends it.
                                Add a Typography line similar to the name above.
                                Format the number so it's readable (e.g. 7,632,735 not 7632735).
                                Hint: use .toLocaleString() on the number. */}
                        </CardContent>
                    </Card>
                ))}
            </Box>
        </Container>
    )
}